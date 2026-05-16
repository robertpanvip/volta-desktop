package com.pan.volta.standalone

import com.intellij.openapi.project.DefaultProject
import com.intellij.openapi.project.ProjectManager
import com.intellij.openapi.util.IconLoader
import com.intellij.openapi.wm.WindowManager
import com.intellij.openapi.wm.StatusBar
import com.intellij.openapi.wm.IdeFrame
import com.pan.volta.VoltaStatusWidgetFactory
import com.pan.volta.refreshVersionForActiveWindow
import java.awt.*
import java.awt.event.*
import java.io.File
import javax.swing.*

fun main() {
    System.setProperty("file.encoding", "UTF-8")
    System.setProperty("sun.jnu.encoding", "UTF-8")
    System.setProperty("java.awt.headless", "false")

    SwingUtilities.invokeLater {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName())
        } catch (e: Exception) {
            e.printStackTrace()
        }

        VoltaApp().start()
    }
}

class VoltaApp {
    private lateinit var frame: JFrame
    private lateinit var statusBar: StatusBar.DefaultStatusBar
    private lateinit var project: DefaultProject
    private lateinit var closeButton: JLabel
    private var isCloseButtonVisible = false

    fun start() {
        val userDir = System.getProperty("user.dir")
        val projectName = userDir.substringAfterLast(File.separatorChar).ifBlank { "Volta-Easy" }

        project = DefaultProject(projectName, userDir)
        (ProjectManager.getInstance() as ProjectManager.DefaultProjectManager).setOpenProjects(project)

        frame = JFrame("Volta-Easy")
        frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        frame.isResizable = false
        frame.isUndecorated = true
        frame.background = Color(45, 80, 90, 1)
        
        try {
            val iconUrl = javaClass.getResource("/icons/node.svg")
            if (iconUrl != null) {
                val transcoder = org.apache.batik.transcoder.image.PNGTranscoder()
                transcoder.addTranscodingHint(org.apache.batik.transcoder.image.PNGTranscoder.KEY_WIDTH, 64f)
                transcoder.addTranscodingHint(org.apache.batik.transcoder.image.PNGTranscoder.KEY_HEIGHT, 64f)
                
                val input = org.apache.batik.transcoder.TranscoderInput(iconUrl.openStream())
                val outputStream = java.io.ByteArrayOutputStream()
                val output = org.apache.batik.transcoder.TranscoderOutput(outputStream)
                
                transcoder.transcode(input, output)
                
                val pngBytes = outputStream.toByteArray()
                val image = javax.imageio.ImageIO.read(java.io.ByteArrayInputStream(pngBytes))
                if (image != null) {
                    frame.iconImage = image
                    println("App icon set successfully")
                }
            }
        } catch (e: Exception) {
            println("Failed to load app icon: ${e.message}")
            e.printStackTrace()
        }

        val ideFrame: IdeFrame = object : IdeFrame {
            override fun getProject(): com.intellij.openapi.project.Project = project
            override fun getComponent(): javax.swing.JComponent = frame.rootPane
            override fun getWindow(): Window = frame
        }
        (WindowManager.getInstance() as WindowManager.DefaultWindowManager).registerFrame(project, ideFrame)

        statusBar = StatusBar.DefaultStatusBar()

        closeButton = JLabel("x").apply {
            font = Font("Arial", Font.BOLD, 16)
            foreground = Color(0x999999)
            cursor = Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
            isVisible = false
            preferredSize = Dimension(30, 40)
            minimumSize = Dimension(30, 40)
            horizontalAlignment = SwingConstants.CENTER
            verticalAlignment = SwingConstants.CENTER
            addMouseListener(object : MouseAdapter() {
                override fun mouseEntered(e: MouseEvent?) {
                    foreground = Color(0xFF4444)
                }

                override fun mouseExited(e: MouseEvent?) {
                    foreground = Color(0x999999)
                }

                override fun mouseClicked(e: MouseEvent?) {
                    System.exit(0)
                }
            })
        }

        frame.rootPane.isOpaque = false
        frame.layeredPane.isOpaque = false

        val statusBarComponent = statusBar.component
        statusBarComponent.preferredSize = Dimension(150, 40)
        statusBarComponent.minimumSize = Dimension(100, 40)
        statusBarComponent.layout = BorderLayout(0, 0)
        statusBarComponent.add(closeButton, BorderLayout.EAST)

        val mainPanel = JPanel(BorderLayout(0, 0)).apply {
            isOpaque = false
            border = BorderFactory.createEmptyBorder(0, 0, 0, 0)
            add(statusBarComponent, BorderLayout.CENTER)
        }

        frame.contentPane = mainPanel
        (frame.contentPane as JComponent).isOpaque = false

        val factory = VoltaStatusWidgetFactory()
        factory.watchFocus()
        val widget = factory.createWidget(project)
        statusBar.addWidget(widget)

        if (widget is com.intellij.openapi.wm.StatusBarWidget.CustomStatusBarWidget) {
            val widgetComponent = widget.component
            widgetComponent.preferredSize = Dimension(140, 40)
            widgetComponent.minimumSize = Dimension(100, 40)
        }

        val mouseAdapter = object : MouseAdapter() {
            override fun mouseEntered(e: MouseEvent?) {
                println("Mouse entered")
                showCloseButton()
            }

            override fun mouseExited(e: MouseEvent?) {
                println("Mouse exited")
                hideCloseButton()
            }
        }

        mainPanel.addMouseListener(mouseAdapter)
        statusBar.component.addMouseListener(mouseAdapter)
        
        val widgetMouseAdapter = object : MouseAdapter() {
            override fun mouseEntered(e: MouseEvent?) {
                showCloseButton()
            }

            override fun mouseExited(e: MouseEvent?) {
                hideCloseButton()
            }
        }

        if (widget is com.intellij.openapi.wm.StatusBarWidget.CustomStatusBarWidget) {
            widget.component.addMouseListener(widgetMouseAdapter)
        }

        closeButton.addMouseListener(object : MouseAdapter() {
            override fun mouseEntered(e: MouseEvent?) {
                showCloseButton()
                closeButton.foreground = Color(0xFF4444)
            }

            override fun mouseExited(e: MouseEvent?) {
                closeButton.foreground = Color(0x999999)
                hideCloseButton()
            }

            override fun mouseClicked(e: MouseEvent?) {
                System.exit(0)
            }
        })

        frame.addWindowListener(object : java.awt.event.WindowAdapter() {
            override fun windowActivated(e: java.awt.event.WindowEvent?) {
                refreshVersionForActiveWindow()
            }
        })

        frame.pack()
        centerAtLeft()
        
        val arcRadius = 16
        val size = frame.size
        val shape = java.awt.geom.RoundRectangle2D.Double(
            0.0, 0.0,
            size.width.toDouble(), size.height.toDouble(),
            arcRadius.toDouble(), arcRadius.toDouble()
        )
        try {
            frame.shape = shape
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        frame.isVisible = true
        
        SwingUtilities.invokeLater {
            closeButton.isVisible = false
            isCloseButtonVisible = false
            frame.pack()
        }
    }

    private fun showCloseButton() {
        if (!isCloseButtonVisible) {
            println("showCloseButton called")
            isCloseButtonVisible = true
            closeButton.isVisible = true
            closeButton.repaint()
        }
    }

    private fun hideCloseButton() {
        if (isCloseButtonVisible) {
            println("hideCloseButton called")
            isCloseButtonVisible = false
            closeButton.isVisible = false
            closeButton.repaint()
        }
    }

    private fun isMouseOverWindow(e: MouseEvent?): Boolean {
        if (e == null) return false
        val component = e.component
        val point = SwingUtilities.convertPoint(component, e.point, frame)
        return frame.contains(point)
    }

    private fun centerAtLeft() {
        val screenSize = Toolkit.getDefaultToolkit().screenSize
        val frameSize = frame.size
        val margin = 20
        frame.setLocation(
            margin,
            (screenSize.height - frameSize.height) / 2
        )
    }
}
