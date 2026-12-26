import javax.swing.*;
import java.awt.*;
import java.util.*;

public class QuizApp extends JFrame {

   

    static final Color PURPLE = new Color(108, 76, 220);
    static final Color DARK_PURPLE = new Color(73, 45, 160);
    static final Color PINK = new Color(235, 87, 168);
    static final Color BLUE = new Color(45, 120, 220);
    static final Color GREEN = new Color(35, 170, 90);
    static final Color RED = new Color(220, 60, 70);
    static final Color ORANGE = new Color(245, 145, 45);

    static final Color LIGHT_BG =
            new Color(245, 243, 255);

    static final Color WHITE = Color.WHITE;

    static final Color DARK =
            new Color(45, 45, 60);

   

    static class Question {

        String question;
        String[] options;
        String answer;

        Question(
                String question,
                String[] options,
                String answer) {

            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

   

    CardLayout cardLayout;
    JPanel mainPanel;

    JTextField nameField;
    JComboBox<String> topicBox;

    JLabel questionNumberLabel;
    JLabel questionLabel;

    JRadioButton[] options = new JRadioButton[4];

    ButtonGroup optionGroup;

    JButton previousButton;
    JButton nextButton;

    ArrayList<Question> questions =
            new ArrayList<>();

    int[] selectedAnswers;

    int currentQuestion = 0;

    String studentName;
    String selectedTopic;

    

    public QuizApp() {

        setTitle("Smart Quiz Application");

        setSize(1000, 700);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        cardLayout = new CardLayout();

        mainPanel =
                new JPanel(cardLayout);

        mainPanel.add(
                createWelcomePanel(),
                "WELCOME"
        );

        mainPanel.add(
                createQuizPanel(),
                "QUIZ"
        );

        add(mainPanel);

        cardLayout.show(
                mainPanel,
                "WELCOME"
        );
    }

    

    JPanel createWelcomePanel() {

        JPanel background =
                new JPanel(new GridBagLayout());

        background.setBackground(
                LIGHT_BG
        );

        JPanel card =
                new JPanel();

        card.setPreferredSize(
                new Dimension(650, 520)
        );

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                PURPLE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                35,
                                45,
                                35,
                                45
                        )
                )
        );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

      

        JLabel title =
                new JLabel(
                        "SMART QUIZ"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        42
                )
        );

        title.setForeground(PURPLE);

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(title);


        JLabel subtitle =
                new JLabel(
                        "Test Your Knowledge"
                );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        20
                )
        );

        subtitle.setForeground(
                new Color(
                        100,
                        100,
                        120
                )
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(
                Box.createVerticalStrut(8)
        );

        card.add(subtitle);

        card.add(
                Box.createVerticalStrut(35)
        );

      

        JLabel nameLabel =
                new JLabel(
                        "Student Name"
                );

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        nameLabel.setForeground(DARK);

        nameLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(nameLabel);

        card.add(
                Box.createVerticalStrut(8)
        );

        nameField =
                new JTextField();

        nameField.setMaximumSize(
                new Dimension(
                        450,
                        45
                )
        );

        nameField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        17
                )
        );

        nameField.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                PURPLE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                12,
                                5,
                                12
                        )
                )
        );

        card.add(nameField);

        card.add(
                Box.createVerticalStrut(25)
        );

      

        JLabel topicLabel =
                new JLabel(
                        "Choose Quiz Topic"
                );

        topicLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        topicLabel.setForeground(DARK);

        topicLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(topicLabel);

        card.add(
                Box.createVerticalStrut(8)
        );

        String[] topics = {
                "Java",
                "DBMS",
                "Data Structures",
                "Python"
        };

        topicBox =
                new JComboBox<>(topics);

        topicBox.setMaximumSize(
                new Dimension(
                        450,
                        45
                )
        );

        topicBox.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        topicBox.setBackground(WHITE);

        card.add(topicBox);

        card.add(
                Box.createVerticalStrut(35)
        );

       

        JButton startButton =
                createButton(
                        "▶  START QUIZ",
                        PURPLE
                );

        startButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        startButton.setPreferredSize(
                new Dimension(
                        260,
                        55
                )
        );

        startButton.setMinimumSize(
                new Dimension(
                        260,
                        55
                )
        );

        startButton.setMaximumSize(
                new Dimension(
                        260,
                        55
                )
        );

        startButton.addActionListener(
                e -> startQuiz()
        );

        card.add(startButton);

        background.add(card);

        return background;
    }

   

    JPanel createQuizPanel() {

        JPanel background =
                new JPanel(
                        new BorderLayout()
                );

        background.setBackground(
                LIGHT_BG
        );

     

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                DARK_PURPLE
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        25,
                        18,
                        25
                )
        );

        JLabel quizTitle =
                new JLabel(
                        "🧠  SMART QUIZ"
                );

        quizTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        quizTitle.setForeground(
                WHITE
        );

        header.add(
                quizTitle,
                BorderLayout.WEST
        );

        questionNumberLabel =
                new JLabel();

        questionNumberLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        questionNumberLabel.setForeground(
                WHITE
        );

        header.add(
                questionNumberLabel,
                BorderLayout.EAST
        );

        background.add(
                header,
                BorderLayout.NORTH
        );

        

        JPanel center =
                new JPanel();

        center.setBackground(
                LIGHT_BG
        );

        center.setLayout(
                new BoxLayout(
                        center,
                        BoxLayout.Y_AXIS
                )
        );

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        50,
                        20,
                        50
                )
        );

        

        JPanel questionCard =
                new JPanel(
                        new BorderLayout()
                );

        questionCard.setBackground(
                WHITE
        );

        questionCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                PURPLE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                25,
                                30,
                                25,
                                30
                        )
                )
        );

        questionLabel =
                new JLabel();

        questionLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        21
                )
        );

        questionLabel.setForeground(
                DARK
        );

        questionCard.add(
                questionLabel,
                BorderLayout.CENTER
        );

        center.add(questionCard);

        center.add(
                Box.createVerticalStrut(25)
        );

       

        optionGroup =
                new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            final int index = i;

            options[i] =
                    new JRadioButton();

            options[i].setFont(
                    new Font(
                            "Arial",
                            Font.PLAIN,
                            17
                    )
            );

            options[i].setForeground(
                    DARK
            );

            options[i].setBackground(
                    WHITE
            );

            options[i].setFocusPainted(
                    false
            );

            options[i].setBorder(
                    BorderFactory.createEmptyBorder(
                            12,
                            15,
                            12,
                            15
                    )
            );

            optionGroup.add(
                    options[i]
            );

            JPanel optionCard =
                    new JPanel(
                            new BorderLayout()
                    );

            optionCard.setBackground(
                    WHITE
            );

            optionCard.setBorder(
                    BorderFactory.createLineBorder(
                            new Color(
                                    220,
                                    215,
                                    240
                            ),
                            1
                    )
            );

            optionCard.add(
                    options[i],
                    BorderLayout.CENTER
            );

            center.add(optionCard);

            center.add(
                    Box.createVerticalStrut(10)
            );

            options[i].addActionListener(
                    e -> {

                        for (int j = 0;
                                j < 4;
                                j++) {

                            options[j]
                                    .getParent()
                                    .setBackground(
                                            WHITE
                                    );
                        }

                        options[index]
                                .getParent()
                                .setBackground(
                                        new Color(
                                                238,
                                                233,
                                                255
                                        )
                                );
                    }
            );
        }

        background.add(
                center,
                BorderLayout.CENTER
        );

      

        JPanel bottom =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                30,
                                15
                        )
                );

        bottom.setBackground(
                WHITE
        );

        previousButton =
                createButton(
                        "←  PREVIOUS",
                        BLUE
                );

        nextButton =
                createButton(
                        "NEXT  →",
                        PINK
                );

        // Make buttons BIG
        previousButton.setPreferredSize(
                new Dimension(
                        190,
                        55
                )
        );

        nextButton.setPreferredSize(
                new Dimension(
                        190,
                        55
                )
        );

        previousButton.addActionListener(
                e -> previousQuestion()
        );

        nextButton.addActionListener(
                e -> nextQuestion()
        );

        bottom.add(
                previousButton
        );

        bottom.add(
                nextButton
        );

        background.add(
                bottom,
                BorderLayout.SOUTH
        );

        return background;
    }

   

    JButton createButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        button.setForeground(
                Color.WHITE
        );

       
        button.setBackground(
                color
        );

        button.setOpaque(
                true
        );

        button.setContentAreaFilled(
                true
        );

        button.setBorderPainted(
                false
        );

        button.setFocusPainted(
                false
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                color.darker(),
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                25,
                                10,
                                25
                        )
                )
        );

    
        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e) {

                        button.setBackground(
                                color.darker()
                        );

                        button.setForeground(
                                Color.WHITE
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e) {

                        button.setBackground(
                                color
                        );

                        button.setForeground(
                                Color.WHITE
                        );
                    }
                }
        );

        return button;
    }

   

    void startQuiz() {

        studentName =
                nameField
                        .getText()
                        .trim();

        if (studentName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your name.",
                    "Name Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        selectedTopic =
                topicBox
                        .getSelectedItem()
                        .toString();

        loadQuestions(
                selectedTopic
        );

        selectedAnswers =
                new int[
                        questions.size()
                ];

        Arrays.fill(
                selectedAnswers,
                -1
        );

        currentQuestion = 0;

        updateQuestion();

        cardLayout.show(
                mainPanel,
                "QUIZ"
        );
    }

   
    void loadQuestions(
            String topic) {

        questions.clear();

        if (topic.equals("Java")) {

            questions.add(
                    new Question(
                            "Which keyword is used to inherit a class in Java?",
                            new String[]{
                                    "implements",
                                    "extends",
                                    "inherits",
                                    "super"
                            },
                            "extends"
                    )
            );

            questions.add(
                    new Question(
                            "Which method is the starting point of a Java program?",
                            new String[]{
                                    "start()",
                                    "run()",
                                    "main()",
                                    "begin()"
                            },
                            "main()"
                    )
            );

            questions.add(
                    new Question(
                            "Which of these is NOT a primitive data type?",
                            new String[]{
                                    "int",
                                    "float",
                                    "String",
                                    "char"
                            },
                            "String"
                    )
            );

            questions.add(
                    new Question(
                            "Which keyword is used to create an object?",
                            new String[]{
                                    "class",
                                    "object",
                                    "new",
                                    "create"
                            },
                            "new"
                    )
            );

            questions.add(
                    new Question(
                            "What does JVM stand for?",
                            new String[]{
                                    "Java Variable Method",
                                    "Java Virtual Machine",
                                    "Java Visual Machine",
                                    "Java Verified Machine"
                            },
                            "Java Virtual Machine"
                    )
            );

            questions.add(
                    new Question(
                            "Which concept allows the same method name with different parameters?",
                            new String[]{
                                    "Inheritance",
                                    "Overloading",
                                    "Encapsulation",
                                    "Abstraction"
                            },
                            "Overloading"
                    )
            );

            questions.add(
                    new Question(
                            "Which symbol is used to end a Java statement?",
                            new String[]{
                                    ".",
                                    ",",
                                    ";",
                                    ":"
                            },
                            ";"
                    )
            );

            questions.add(
                    new Question(
                            "Which access modifier provides the widest access?",
                            new String[]{
                                    "private",
                                    "protected",
                                    "default",
                                    "public"
                            },
                            "public"
                    )
            );

            questions.add(
                    new Question(
                            "Which collection does not allow duplicate elements?",
                            new String[]{
                                    "List",
                                    "Set",
                                    "ArrayList",
                                    "Vector"
                            },
                            "Set"
                    )
            );

            questions.add(
                    new Question(
                            "Which keyword is used to define a constant?",
                            new String[]{
                                    "static",
                                    "constant",
                                    "final",
                                    "const"
                            },
                            "final"
                    )
            );
        }

        else if (topic.equals("DBMS")) {

            questions.add(
                    new Question(
                            "What does DBMS stand for?",
                            new String[]{
                                    "Database Management System",
                                    "Data Backup Management System",
                                    "Database Machine System",
                                    "Data Management Software"
                            },
                            "Database Management System"
                    )
            );

            questions.add(
                    new Question(
                            "Which language is used to communicate with a database?",
                            new String[]{
                                    "HTML",
                                    "CSS",
                                    "SQL",
                                    "Java"
                            },
                            "SQL"
                    )
            );

            questions.add(
                    new Question(
                            "Which command is used to retrieve data?",
                            new String[]{
                                    "INSERT",
                                    "SELECT",
                                    "DELETE",
                                    "UPDATE"
                            },
                            "SELECT"
                    )
            );

            questions.add(
                    new Question(
                            "Which key uniquely identifies a record?",
                            new String[]{
                                    "Foreign Key",
                                    "Primary Key",
                                    "Candidate Key",
                                    "Alternate Key"
                            },
                            "Primary Key"
                    )
            );

            questions.add(
                    new Question(
                            "Which command removes a table?",
                            new String[]{
                                    "DELETE",
                                    "REMOVE",
                                    "DROP",
                                    "CLEAR"
                            },
                            "DROP"
                    )
            );

            questions.add(
                    new Question(
                            "Which command adds a new record?",
                            new String[]{
                                    "ADD",
                                    "INSERT",
                                    "CREATE",
                                    "NEW"
                            },
                            "INSERT"
                    )
            );

            questions.add(
                    new Question(
                            "Which of these is a database system?",
                            new String[]{
                                    "MySQL",
                                    "HTML",
                                    "CSS",
                                    "JavaScript"
                            },
                            "MySQL"
                    )
            );

            questions.add(
                    new Question(
                            "What does SQL stand for?",
                            new String[]{
                                    "Structured Query Language",
                                    "Simple Query Language",
                                    "System Query Language",
                                    "Structured Question Language"
                            },
                            "Structured Query Language"
                    )
            );

            questions.add(
                    new Question(
                            "Which command changes existing data?",
                            new String[]{
                                    "CHANGE",
                                    "UPDATE",
                                    "MODIFY",
                                    "ALTER"
                            },
                            "UPDATE"
                    )
            );

            questions.add(
                    new Question(
                            "Which key connects two tables?",
                            new String[]{
                                    "Primary Key",
                                    "Foreign Key",
                                    "Super Key",
                                    "Unique Key"
                            },
                            "Foreign Key"
                    )
            );
        }

        else if (topic.equals("Data Structures")) {

            questions.add(
                    new Question(
                            "Which data structure follows LIFO?",
                            new String[]{
                                    "Queue",
                                    "Stack",
                                    "Array",
                                    "Tree"
                            },
                            "Stack"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure follows FIFO?",
                            new String[]{
                                    "Stack",
                                    "Queue",
                                    "Tree",
                                    "Graph"
                            },
                            "Queue"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure contains nodes and links?",
                            new String[]{
                                    "Array",
                                    "Linked List",
                                    "Stack",
                                    "Queue"
                            },
                            "Linked List"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure is mainly used for recursion?",
                            new String[]{
                                    "Queue",
                                    "Stack",
                                    "Array",
                                    "Graph"
                            },
                            "Stack"
                    )
            );

            questions.add(
                    new Question(
                            "Which is a non-linear data structure?",
                            new String[]{
                                    "Array",
                                    "Stack",
                                    "Queue",
                                    "Tree"
                            },
                            "Tree"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure represents hierarchical relationships?",
                            new String[]{
                                    "Stack",
                                    "Tree",
                                    "Queue",
                                    "Array"
                            },
                            "Tree"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure is commonly used in BFS?",
                            new String[]{
                                    "Stack",
                                    "Queue",
                                    "Tree",
                                    "Array"
                            },
                            "Queue"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure is commonly used in DFS?",
                            new String[]{
                                    "Queue",
                                    "Stack",
                                    "Array",
                                    "Linked List"
                            },
                            "Stack"
                    )
            );

            questions.add(
                    new Question(
                            "What is the first index of a Java array?",
                            new String[]{
                                    "1",
                                    "0",
                                    "-1",
                                    "2"
                            },
                            "0"
                    )
            );

            questions.add(
                    new Question(
                            "Which data structure stores key-value pairs?",
                            new String[]{
                                    "Stack",
                                    "Map",
                                    "Queue",
                                    "Tree"
                            },
                            "Map"
                    )
            );
        }

        else {

            questions.add(
                    new Question(
                            "Which symbol is used for comments in Python?",
                            new String[]{
                                    "//",
                                    "#",
                                    "/*",
                                    "--"
                            },
                            "#"
                    )
            );

            questions.add(
                    new Question(
                            "Which function displays output in Python?",
                            new String[]{
                                    "display()",
                                    "show()",
                                    "print()",
                                    "output()"
                            },
                            "print()"
                    )
            );

            questions.add(
                    new Question(
                            "Which keyword is used to define a function?",
                            new String[]{
                                    "function",
                                    "define",
                                    "def",
                                    "fun"
                            },
                            "def"
                    )
            );

            questions.add(
                    new Question(
                            "Which brackets are used to create a list?",
                            new String[]{
                                    "()",
                                    "{}",
                                    "[]",
                                    "<>"
                            },
                            "[]"
                    )
            );

            questions.add(
                    new Question(
                            "What is the extension of a Python file?",
                            new String[]{
                                    ".java",
                                    ".py",
                                    ".python",
                                    ".pt"
                            },
                            ".py"
                    )
            );

            questions.add(
                    new Question(
                            "Which loop is commonly used to iterate over a sequence?",
                            new String[]{
                                    "while",
                                    "for",
                                    "repeat",
                                    "loop"
                            },
                            "for"
                    )
            );

            questions.add(
                    new Question(
                            "Which data type stores True or False?",
                            new String[]{
                                    "int",
                                    "String",
                                    "boolean",
                                    "float"
                            },
                            "boolean"
                    )
            );

            questions.add(
                    new Question(
                            "Which operator is used for exponentiation?",
                            new String[]{
                                    "^",
                                    "**",
                                    "//",
                                    "%%"
                            },
                            "**"
                    )
            );

            questions.add(
                    new Question(
                            "Which function finds the length of a list?",
                            new String[]{
                                    "size()",
                                    "length()",
                                    "len()",
                                    "count()"
                            },
                            "len()"
                    )
            );

            questions.add(
                    new Question(
                            "Python is mainly a ______ language.",
                            new String[]{
                                    "Low-level",
                                    "Machine-level",
                                    "High-level",
                                    "Assembly-level"
                            },
                            "High-level"
                    )
            );
        }

        Collections.shuffle(questions);
    }

   

    void updateQuestion() {

        Question q =
                questions.get(
                        currentQuestion
                );

        questionNumberLabel.setText(
                "Question "
                        + (currentQuestion + 1)
                        + " / "
                        + questions.size()
        );

        questionLabel.setText(
                "<html><div style='width:780px;'>"
                        + q.question
                        + "</div></html>"
        );

        optionGroup.clearSelection();

        for (int i = 0; i < 4; i++) {

            options[i].setText(
                    q.options[i]
            );

            options[i]
                    .getParent()
                    .setBackground(
                            WHITE
                    );
        }

        
        if (selectedAnswers[
                currentQuestion] != -1) {

            int selected =
                    selectedAnswers[
                            currentQuestion
                    ];

            options[selected]
                    .setSelected(true);

            options[selected]
                    .getParent()
                    .setBackground(
                            new Color(
                                    238,
                                    233,
                                    255
                            )
                    );
        }

        previousButton.setEnabled(
                currentQuestion > 0
        );

        if (currentQuestion ==
                questions.size() - 1) {

            nextButton.setText(
                    "FINISH QUIZ ✓"
            );

            nextButton.setBackground(
                    GREEN
            );

            nextButton.setForeground(
                    WHITE
            );

        } else {

            nextButton.setText(
                    "NEXT  →"
            );

            nextButton.setBackground(
                    PINK
            );

            nextButton.setForeground(
                    WHITE
            );
        }
    }

   

    int getSelectedAnswer() {

        for (int i = 0; i < 4; i++) {

            if (options[i].isSelected()) {

                return i;
            }
        }

        return -1;
    }

    
    void nextQuestion() {

        int selected =
                getSelectedAnswer();

        if (selected == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an answer.",
                    "Answer Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        selectedAnswers[
                currentQuestion
        ] = selected;

        if (currentQuestion <
                questions.size() - 1) {

            currentQuestion++;

            updateQuestion();

        } else {

            showResult();
        }
    }

   

    void previousQuestion() {

        int selected =
                getSelectedAnswer();

        if (selected != -1) {

            selectedAnswers[
                    currentQuestion
            ] = selected;
        }

        if (currentQuestion > 0) {

            currentQuestion--;

            updateQuestion();
        }
    }

   

    void showResult() {

        int correct = 0;
        int wrong = 0;

        for (int i = 0;
                i < questions.size();
                i++) {

            Question q =
                    questions.get(i);

            String selected =
                    q.options[
                            selectedAnswers[i]
                    ];

            if (selected.equals(
                    q.answer)) {

                correct++;

            } else {

                wrong++;
            }
        }

        int total =
                questions.size();

        double percentage =
                ((double) correct
                        / total)
                        * 100;

        JFrame resultFrame =
                new JFrame(
                        "Quiz Results"
                );

        resultFrame.setSize(
                1100,
                800
        );

        resultFrame.setLocationRelativeTo(
                this
        );

        resultFrame.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        JPanel background =
                new JPanel(
                        new BorderLayout()
                );

        background.setBackground(
                LIGHT_BG
        );

       
        JPanel header =
                new JPanel();

        header.setBackground(
                DARK_PURPLE
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel resultTitle =
                new JLabel(
                        "🏆  QUIZ COMPLETED!"
                );

        resultTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        resultTitle.setForeground(
                WHITE
        );

        resultTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(resultTitle);

        JLabel student =
                new JLabel(
                        "Student: "
                                + studentName
                                + "   •   Topic: "
                                + selectedTopic
                );

        student.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        17
                )
        );

        student.setForeground(
                new Color(
                        230,
                        225,
                        255
                )
        );

        student.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        header.add(
                Box.createVerticalStrut(5)
        );

        header.add(student);

        background.add(
                header,
                BorderLayout.NORTH
        );

       

        JPanel stats =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                15,
                                0
                        )
                );

        stats.setBackground(
                LIGHT_BG
        );

        stats.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        25,
                        10,
                        25
                )
        );

        stats.add(
                createStatCard(
                        "SCORE",
                        correct
                                + " / "
                                + total,
                        PURPLE
                )
        );

        stats.add(
                createStatCard(
                        "CORRECT",
                        String.valueOf(
                                correct
                        ),
                        GREEN
                )
        );

        stats.add(
                createStatCard(
                        "WRONG",
                        String.valueOf(
                                wrong
                        ),
                        RED
                )
        );

        stats.add(
                createStatCard(
                        "PERCENTAGE",
                        String.format(
                                "%.1f%%",
                                percentage
                        ),
                        ORANGE
                )
        );

       

        JPanel center =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        center.setBackground(
                LIGHT_BG
        );

        center.add(
                stats,
                BorderLayout.NORTH
        );

       

        PieChartPanel chart =
                new PieChartPanel(
                        correct,
                        wrong
                );

        JPanel chartCard =
                new JPanel(
                        new BorderLayout()
                );

        chartCard.setBackground(
                WHITE
        );

        chartCard.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                PURPLE,
                                2
                        ),
                        "📊 Quiz Statistics"
                )
        );

        chartCard.add(
                chart,
                BorderLayout.CENTER
        );

       
        JTextArea review =
                new JTextArea();

        review.setEditable(
                false
        );

        review.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        review.setLineWrap(
                true
        );

        review.setWrapStyleWord(
                true
        );

        review.setMargin(
                new Insets(
                        15,
                        15,
                        15,
                        15
                )
        );

        StringBuilder text =
                new StringBuilder();

        text.append(
                "QUESTION REVIEW\n\n"
        );

        for (int i = 0;
                i < questions.size();
                i++) {

            Question q =
                    questions.get(i);

            String selected =
                    q.options[
                            selectedAnswers[i]
                    ];

            boolean isCorrect =
                    selected.equals(
                            q.answer
                    );

            text.append(
                    "QUESTION "
                            + (i + 1)
                            + "\n"
            );

            text.append(
                    q.question
                            + "\n\n"
            );

            if (isCorrect) {

                text.append(
                        "YOUR ANSWER: "
                                + selected
                                + "\n"
                );

                text.append(
                        "STATUS: CORRECT ✓\n"
                );

                text.append(
                        "CORRECT ANSWER: "
                                + q.answer
                                + "\n"
                );

            } else {

                text.append(
                        "YOUR ANSWER: "
                                + selected
                                + "\n"
                );

                text.append(
                        "STATUS: WRONG ✗\n"
                );

                text.append(
                        "CORRECT ANSWER: "
                                + q.answer
                                + "\n"
                );
            }

            text.append(
                    "\n----------------------------------------\n\n"
            );
        }

        review.setText(
                text.toString()
        );

        JScrollPane scroll =
                new JScrollPane(
                        review
                );

        JPanel reviewCard =
                new JPanel(
                        new BorderLayout()
                );

        reviewCard.setBackground(
                WHITE
        );

        reviewCard.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                PINK,
                                2
                        ),
                        "📝 QUESTIONS & ANSWERS"
                )
        );

        reviewCard.add(
                scroll,
                BorderLayout.CENTER
        );

        JSplitPane split =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT,
                        chartCard,
                        reviewCard
                );

        split.setDividerLocation(
                350
        );

        split.setResizeWeight(
                0.35
        );

        center.add(
                split,
                BorderLayout.CENTER
        );

        background.add(
                center,
                BorderLayout.CENTER
        );

        

        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                20,
                                12
                        )
                );

        buttons.setBackground(
                WHITE
        );

        JButton restart =
                createButton(
                        "🔄  RESTART QUIZ",
                        BLUE
                );

        JButton exit =
                createButton(
                        "✕  EXIT",
                        RED
                );

        restart.setPreferredSize(
                new Dimension(
                        210,
                        50
                )
        );

        exit.setPreferredSize(
                new Dimension(
                        160,
                        50
                )
        );

        buttons.add(restart);
        buttons.add(exit);

        restart.addActionListener(
                e -> {

                    resultFrame.dispose();

                    cardLayout.show(
                            mainPanel,
                            "WELCOME"
                    );
                }
        );

        exit.addActionListener(
                e -> System.exit(0)
        );

        background.add(
                buttons,
                BorderLayout.SOUTH
        );

        resultFrame.add(
                background
        );

        resultFrame.setVisible(
                true
        );
    }

    

    JPanel createStatCard(
            String title,
            String value,
            Color color) {

        JPanel card =
                new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBackground(
                WHITE
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                color,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                12,
                                10,
                                12,
                                10
                        )
                )
        );

        JLabel titleLabel =
                new JLabel(
                        title
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        titleLabel.setForeground(
                new Color(
                        100,
                        100,
                        110
                )
        );

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel valueLabel =
                new JLabel(
                        value
                );

        valueLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        valueLabel.setForeground(
                color
        );

        valueLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(
                titleLabel
        );

        card.add(
                Box.createVerticalStrut(5)
        );

        card.add(
                valueLabel
        );

        return card;
    }

    

    static class PieChartPanel
            extends JPanel {

        int correct;
        int wrong;

        PieChartPanel(
                int correct,
                int wrong) {

            this.correct = correct;
            this.wrong = wrong;

            setBackground(
                    WHITE
            );
        }

        @Override
        protected void paintComponent(
                Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g;

            int total =
                    correct + wrong;

            if (total == 0) {
                return;
            }

            int size =
                    Math.min(
                            getWidth(),
                            getHeight()
                    ) - 100;

            int x = 30;
            int y = 30;

            double correctAngle =
                    360.0
                            * correct
                            / total;

            // Correct
            g2.setColor(
                    GREEN
            );

            g2.fillArc(
                    x,
                    y,
                    size,
                    size,
                    0,
                    (int) correctAngle
            );

            // Wrong
            g2.setColor(
                    RED
            );

            g2.fillArc(
                    x,
                    y,
                    size,
                    size,
                    (int) correctAngle,
                    360
                            - (int) correctAngle
            );

            // Correct legend
            int legendX =
                    x + size + 20;

            g2.setColor(
                    GREEN
            );

            g2.fillRoundRect(
                    legendX,
                    70,
                    18,
                    18,
                    5,
                    5
            );

            g2.setColor(
                    DARK
            );

            g2.drawString(
                    "Correct: "
                            + correct,
                    legendX + 25,
                    84
            );

            // Wrong legend
            g2.setColor(
                    RED
            );

            g2.fillRoundRect(
                    legendX,
                    115,
                    18,
                    18,
                    5,
                    5
            );

            g2.setColor(
                    DARK
            );

            g2.drawString(
                    "Wrong: "
                            + wrong,
                    legendX + 25,
                    129
            );
        }
    }

    

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    QuizApp app =
                            new QuizApp();

                    app.setVisible(
                            true
                    );
                }
        );
    }
}