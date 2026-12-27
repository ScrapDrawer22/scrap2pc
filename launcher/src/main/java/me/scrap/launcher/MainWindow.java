package me.scrap.launcher;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.geom.Area;
import java.io.File;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class MainWindow extends JFrame {
    private static final Color BACKGROUND_COLOR       = new Color(40, 41, 44);
    private static final Color BACKGROUND_COLOR_LIGHT = new Color(40+20, 41+20, 44+20);

    private static final Color COLOR_SUCCESS = new Color(40, 100, 40);
    private static final Color COLOR_ERROR   = new Color(100, 40, 40);
    private static final Color COLOR_WAIT    = new Color(40, 100, 100);

    private List<JButton> buttons = new ArrayList<>();
    private void disableButtons() {
        for (JButton button : buttons) {
            button.setEnabled(false);
        }
    }
    private void enableButtons() {
        for (JButton button : buttons) {
            button.setEnabled(true);
        }
    }

    public MainWindow(Processor processor, String projectDir) {
        processor.rootProj = new File(projectDir);
        processor.rootProj.mkdirs();
        processor.assetsDir = new File(projectDir, "data/assets");
        processor.assetsDir.mkdirs();
        processor.jarFile = new File(projectDir, "data/gamejar/game.jar");
        processor.jarFile.getParentFile().mkdirs();

        String property = System.getProperty("gamedata");
        if (property == null || property.isEmpty()) {
            String appData = System.getenv("APPDATA");
            String base = appData != null ? appData : System.getProperty("user.home");
            processor.gameDir = new File(base, ".scrapclicker2");
        } else {
            processor.gameDir = new File(property).getAbsoluteFile();
        }
        processor.gameDir.mkdirs();

        processor.wrapperJar = new File(projectDir, "wrapper/build/libs/wrapper.jar");
        processor.wrapperJar.getParentFile().mkdirs();
        processor.wrapperLibs = new File(projectDir, "data/libs");
        processor.wrapperLibs.mkdirs();


        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        PanelA panel = new PanelA();
        panel.setBackground(BACKGROUND_COLOR);


        // File input
        JButton fileButton = new JButton("Choose file...");
        buttons.add(fileButton);
        fileButton.setMargin(new Insets(0, 0, 0, 0));
        panel.placeTopLeft(fileButton, 2, 2, 17, 5);

        JTextArea filename = new JTextArea("");
        filename.setFocusable(false);
        filename.setEditable(false);
        filename.setLineWrap(true);
        filename.setOpaque(true);
        filename.setFont(UIManager.getFont("Label.font"));
        filename.setBackground(BACKGROUND_COLOR_LIGHT);
        filename.setForeground(Color.WHITE);
        panel.placeBelow(filename, fileButton, 1, 17, 10);

        fileButton.addActionListener(e -> {
            File file = chooseFile("Game APK", ".apk", null);
            if (file != null) {
                filename.setText(file.getName());
                processor.apkFile = file;
            }
        });

        JTextArea[] steps = new JTextArea[6];
        JButton[] stepsButtons = new JButton[6];
        for (int i = 0; i < 6; i++) {
            steps[i] = new JTextArea();
            steps[i].setFocusable(false);
            steps[i].setEditable(false);
            steps[i].setLineWrap(true);
            steps[i].setOpaque(true);
            steps[i].setFont(UIManager.getFont("Label.font"));
            steps[i].setBackground(BACKGROUND_COLOR_LIGHT);
            steps[i].setForeground(Color.WHITE);
            if (i == 0) {
                panel.placeTopRight(steps[i], 2, 50-5, 17, 5);
            } else {
                panel.placeBelow(steps[i], steps[i-1], 2, 17, 5);
            }

            stepsButtons[i] = new JButton("Do");
            buttons.add(stepsButtons[i]);
            stepsButtons[i].setMargin(new Insets(0, 0, 0, 0));
            panel.placeLeftOf(stepsButtons[i], steps[i], 2, 5, 5);
        }
        steps[0].setText("Build d2j");
        steps[1].setText("Build tools");
        steps[2].setText("Apk to jar");
        steps[3].setText("Extract assets");
        steps[4].setText("Build wrapper");
        steps[5].setText("Prepare libs");


        processor.callback$pre_error = result -> {
            steps[0].setBackground(BACKGROUND_COLOR_LIGHT);
        };
        processor.callback$build_d2j = result -> {
            if (!result.success) {
                steps[0].setBackground(COLOR_ERROR);
            } else {
                steps[0].setBackground(COLOR_SUCCESS);
                steps[1].setBackground(COLOR_WAIT);
            }
        };
        processor.callback$build_tools = result -> {
            if (!result.success) {
                steps[1].setBackground(COLOR_ERROR);
            } else {
                steps[1].setBackground(COLOR_SUCCESS);
                steps[2].setBackground(COLOR_WAIT);
            }
        };
        processor.callback$apk2jar = result -> {
            if (!result.success) {
                steps[2].setBackground(COLOR_ERROR);
            } else {
                steps[2].setBackground(COLOR_SUCCESS);
                steps[3].setBackground(COLOR_WAIT);
            }
        };
        processor.callback$apk2assets = result -> {
            if (!result.success) {
                steps[3].setBackground(COLOR_ERROR);
            } else {
                steps[3].setBackground(COLOR_SUCCESS);
                steps[4].setBackground(COLOR_WAIT);
            }
        };
        processor.callback$build_wrapper = result -> {
            if (!result.success) {
                steps[4].setBackground(COLOR_ERROR);
            } else {
                steps[4].setBackground(COLOR_SUCCESS);
                steps[5].setBackground(COLOR_WAIT);
            }
        };
        processor.callback$prepare_libs = result -> {
            if (!result.success) {
                steps[5].setBackground(COLOR_ERROR);
            } else {
                steps[5].setBackground(COLOR_SUCCESS);
            }
        };

        // Patch text, patch button
        JTextArea patchText = new JTextArea("");
        patchText.setFocusable(false);
        patchText.setEditable(false);
        patchText.setLineWrap(true);
        patchText.setOpaque(true);
        patchText.setWrapStyleWord(true);
        patchText.setFont(UIManager.getFont("Label.font"));
        patchText.setBackground(BACKGROUND_COLOR_LIGHT);
        patchText.setForeground(Color.WHITE);


        JButton patchButton = new JButton("Patch");
        buttons.add(patchButton);
        patchButton.setMargin(new Insets(0, 0, 0, 0));
        patchButton.addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            for (JTextArea area : steps) {
                area.setBackground(BACKGROUND_COLOR_LIGHT);
            }
            steps[0].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.begin();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            patchText.setText(result.msg);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                    }
                }
            };
            worker.execute();
        });
        panel.placeCenterX(patchButton, 2, 10, 10);

        panel.placeRightOf(patchText, patchButton, 2, 30, 10);



        JButton runButton = new JButton("Run");
        buttons.add(runButton);
        runButton.setMargin(new Insets(0, 0, 0, 0));
        runButton.addActionListener(e -> {
            disableButtons();
            runButton.setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.run();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            runButton.setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            runButton.setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        runButton.setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        panel.placeLeftOf(runButton, patchButton, 2, 10, 10);



        stepsButtons[0].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[0].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.build_d2j();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[0].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[0].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[0].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        stepsButtons[1].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[1].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.build_tools();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[1].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[1].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[1].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        stepsButtons[2].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[2].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.apk2jar();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[2].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[2].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[2].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        stepsButtons[3].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[3].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.apk2assets();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[3].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[3].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[3].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        stepsButtons[4].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[4].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.build_wrapper();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[4].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[4].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[4].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });
        stepsButtons[5].addActionListener(e -> {
            disableButtons();
            patchText.setText("");
            steps[5].setBackground(COLOR_WAIT);
            SwingWorker<Result, Void> worker = new SwingWorker<Result, Void>() {
                @Override
                protected Result doInBackground() {
                    return processor.prepare_libs();
                }

                @Override
                protected void done() {
                    enableButtons();

                    try {
                        Result result = get();

                        if (!result.success) {
                            steps[5].setBackground(COLOR_ERROR);
                            patchText.setText(result.msg);
                        } else {
                            steps[5].setBackground(COLOR_SUCCESS);
                        }
                    } catch (ExecutionException | InterruptedException | ConcurrentModificationException e) {
                        patchText.setText("Unknown error");
                        steps[5].setBackground(COLOR_ERROR);
                    }
                }
            };
            worker.execute();
        });



        this.add(panel);
        this.pack();
        this.setVisible(true);
    }

    private File chooseFile(String title, String match, String matchDescription) {
        try {
            FileDialog dialog = new FileDialog(this, title, FileDialog.LOAD);

            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                dialog.setFile("*"+match);
            } else {
                dialog.setFilenameFilter((dir, name) -> name.toLowerCase().endsWith(match));
            }

            dialog.setVisible(true);

            String name = dialog.getFile();
            return name == null ? null : new File(dialog.getDirectory(), name);
        } catch (Exception e) {
            e.printStackTrace();

            JFileChooser chooser = new JFileChooser();
            if (matchDescription == null) {
                matchDescription = match.substring(1).toUpperCase() + " files";
            }
            chooser.setFileFilter(new FileNameExtensionFilter(matchDescription, match.substring(1)));
            return chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION
                    ? chooser.getSelectedFile()
                    : null;
        }
    }
}
