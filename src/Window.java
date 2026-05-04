import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Window extends JFrame {

    //  TELA DE LOGIN
    private void componenteCriar(){
        lblemail = new JLabel("Email");
        lblemail.setBounds(110, 30, 140, 35);
        getContentPane().add(lblemail);
        lblemail.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        txEmail = new JTextField();
        txEmail.setBounds(160, 30, 220, 35);
        getContentPane().add(txEmail);

        lblSenha = new JLabel("Senha");
        lblSenha.setBounds(110, 77, 140, 35);
        getContentPane().add(lblSenha);
        lblSenha.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        txsenha = new JPasswordField();
        txsenha.setBounds(160, 77, 220, 35);
        getContentPane().add(txsenha);

        checkLembrar = new JCheckBox("Lembrar senha");
        checkLembrar.setBounds(160, 110, 150, 20);
        getContentPane().add(checkLembrar);

        btnEntrar = new JButton(new AbstractAction("Entrar") {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = txEmail.getText();
                String senha = new String(txsenha.getPassword());
                if(email.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Campo vazio");
                    txEmail.requestFocus();
                    return;
                }

                if(senha.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Campo vazio");
                    txsenha.requestFocus();
                    return;
                }

                String[] dados = lerLogin();
                String usuarioSalvo = dados[0];
                String senhaSalva = dados[1];


                if(email.equalsIgnoreCase("adm") && senha.equalsIgnoreCase("adm")){
                    JOptionPane.showMessageDialog(null, "Acesso autorizado");
                    if(checkLembrar.isSelected()){
                        salvarLogin(email, senha);
                    }
                    getContentPane().removeAll();
                    repaint();

                    LoginWindow();
                }
                else{
                    JOptionPane.showMessageDialog(null, "acesso negado");
                }
            }
        });
        btnEntrar.setBounds(200, 140, 100, 25);
        getContentPane().add(btnEntrar);

    }
    private void salvarLogin(String email, String senha) {
        try {
            FileWriter writer = new FileWriter("login.txt");
            writer.write("usuario=" + email + "\n");
            writer.write("senha=" + senha);
            writer.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar login");
        }
    }

    private String[] lerLogin() {
        String usuario = "";
        String senha = "";

        try {
            BufferedReader reader = new BufferedReader(new FileReader("login.txt"));
            String linha;

            while ((linha = reader.readLine()) != null) {
                if (linha.startsWith("usuario=")) {
                    usuario = linha.split("=")[1];
                }
                if (linha.startsWith("senha=")) {
                    senha = linha.split("=")[1];
                }
            }

            reader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erro ao ler arquivo");
        }

        return new String[]{usuario, senha};
    }

    private void carregarLogin() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("login.txt"));
            String linha;

            while ((linha = reader.readLine()) != null) {
                if (linha.startsWith("usuario=")) {
                    txEmail.setText(linha.split("=")[1]);
                }
                if (linha.startsWith("senha=")) {
                    txsenha.setText(linha.split("=")[1]);
                }
            }

            reader.close();
            checkLembrar.setSelected(true);

        } catch (IOException e) {

        }
    }

    public Window(){
        setSize(500, 300);
        setTitle("System login");
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        componenteCriar();
        carregarLogin();

        setVisible(true);
    }

    private JButton btnEntrar;
    private JTextField txEmail;
    private JPasswordField txsenha;
    private JLabel lblemail;
    private JLabel lblSenha;
    private JCheckBox checkLembrar;

    private JPanel applyDiscountPanel;
    private JTextField txtDescInicial, txtDesc, txtResultadoDesc;
    private JLabel lblDescInicial, lblDesc, lblResultadoDesc;
    private TitledBorder titleApplyDiscount;
    private JButton btnDiscount;

    private JPanel increasePanel;
    private JTextField txtIncrInicial, txtIncr, txtResultIncr;
    private JLabel lblIncrInicial, lblIncr, lblResultIncr;
    private TitledBorder titleIncrease;
    private JButton btnIncrease;

    private JPanel samplingPanel;
    private JTextField txtSampTotal, txtSampPorc, txtCorrespondeSamp;
    private JLabel lblSampTotal, lblSampPorc, lblSampCorrespondeSamp;
    private TitledBorder titleCalcularSamp;
    private JButton btnSampling;

    private JPanel percentPanel;
    private JTextField txtPercTotal, txtPart, txtCorrespondePerc;
    private JLabel lblPercTotal, lblPart, lblCorrespondePerc, lblSimboloPerc;
    private TitledBorder titleCalcularPercentual;
    private JButton btnPercentage;

    private JPanel percentChangePanel;
    private JTextField txtOriginalValue, txtdiscountPrice, txtPercOff;
    private JLabel lblOriginalValue, lblDiscountPrice, lblPercOff;
    private TitledBorder titlePercentChange;
    private JButton btnPercOff;

    private JPanel deltaVariationPanel;
    private JTextField txtDeltaInicial, txtDeltaFinal, txtDeltaDiff;
    private JLabel lblDeltaInicial, lblDeltaFinal, lblDeltaDiff;
    private TitledBorder titleDeltaVariation;
    private JButton btnDelta;

    private JPanel originalValuePanel;
    private JTextField txtFinalValue, txtDiscValue, txtInicialValueResult;
    private JLabel lblFinalValue, lblDiscValue, lblInicialValue;
    private TitledBorder titleOriginalValue;
    private JButton btnOriginal;

    private JPanel regraTresPanel;
    private JTextField txtA, txtB, txtR1, txtR2;
    private JLabel lblA, lblB, lblR1, lblR2;
    private JButton btnRegraTres;
    private TitledBorder titleRegratres;

    private JPanel generatePassPanel;
    private JTextField txtPass;
    private JLabel lblUppercase, lblLowercase, lblSpecialChar, lblNum;
    private JButton btnGeneratePass;
    private JCheckBox checkUppercase, checkLowercase, checkSpecialChar, checkNum;
    private TitledBorder titleGeneratePass;
    private SpinnerNumberModel spinnerQtdCharNum;
    private JSpinner spinnerNumChar;

    public void LoginWindow(){
        setSize(1550, 850);
        setTitle("Math Tools");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        home();
        setVisible(true);
    }

    private void home(){
        setLayout(null);
        Font titleFont = new Font(Font.SANS_SERIF, Font.BOLD, 17);
        Color blue = Color.BLUE;

        //  PAINEL APLICAR DESCONTO
        applyDiscountPanel = new JPanel();
        applyDiscountPanel.setBounds(10,10,330,180);
        titleApplyDiscount = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Aplicar desconto %");
        titleApplyDiscount.setTitleFont(titleFont);
        titleApplyDiscount.setTitleJustification(TitledBorder.CENTER);
        applyDiscountPanel.setBorder(titleApplyDiscount);
        add(applyDiscountPanel);
        applyDiscountPanel.setLayout(null);
        CalcularDescontoWindow(applyDiscountPanel);

        // PAINEL ACRESCIMO
        increasePanel = new JPanel();
        increasePanel.setBounds(350, 10, 330, 180);
        titleIncrease = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Incrementar desconto %");
        titleIncrease.setTitleFont(titleFont);
        titleIncrease.setTitleJustification(TitledBorder.CENTER);
        increasePanel.setBorder(titleIncrease);
        add(increasePanel);
        increasePanel.setLayout(null);
        CalcularAcrescimoWindow(increasePanel);

        //  PAINEL AMOSTRAGEM 1
        samplingPanel = new JPanel();
        samplingPanel.setBounds(690, 10, 330, 180);
        titleCalcularSamp = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(blue), "Quanto X% representa de Y");
        titleCalcularSamp.setTitleFont(titleFont);
        titleCalcularSamp.setTitleJustification(TitledBorder.CENTER);
        samplingPanel.setBorder(titleCalcularSamp);
        add(samplingPanel);
        samplingPanel.setLayout(null);
        CalcularSamplingWindow(samplingPanel);

        //  PAINEL AMOSTRAGEM 2
        percentPanel = new JPanel();
        percentPanel.setBounds(1030, 10, 330, 180);
        titleCalcularPercentual = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(blue), "Quanto X representa de Y");
        titleCalcularPercentual.setTitleFont(titleFont);
        titleCalcularPercentual.setTitleJustification(TitledBorder.CENTER);
        percentPanel.setBorder(titleCalcularPercentual);
        add(percentPanel);
        percentPanel.setLayout(null);
        CalcularPercentage(percentPanel);

        // PAINEL QUAL FOI DESCONTO
        percentChangePanel = new JPanel();
        percentChangePanel.setBounds(10,200,330,180);
        titlePercentChange = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Valor era A e paguei B, qual foi desconto%?");
        titlePercentChange.setTitleFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        titlePercentChange.setTitleJustification(TitledBorder.CENTER);
        percentChangePanel.setBorder(titlePercentChange);
        add(percentChangePanel);
        percentChangePanel.setLayout(null);
        PercentChangeWindow(percentChangePanel);

        //  PAINEL VARIAÇAO DELTA
        deltaVariationPanel = new JPanel();
        deltaVariationPanel.setBounds(350,200,330,180);
        titleDeltaVariation = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Variaçao delta - Diferença % entre valores");
        titleDeltaVariation.setTitleFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        titleDeltaVariation.setTitleJustification(TitledBorder.CENTER);
        deltaVariationPanel.setBorder(titleDeltaVariation);
        add(deltaVariationPanel);
        deltaVariationPanel.setLayout(null);
        DeltaVariationWindow(deltaVariationPanel);

        //  PAINEL DESCOBRIR VALOR ORIGINAL
        originalValuePanel = new JPanel();
        originalValuePanel.setBounds(690,200,330,180);
        titleOriginalValue = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Qual era valor original");
        titleOriginalValue.setTitleFont(titleFont);
        titleOriginalValue.setTitleJustification(TitledBorder.CENTER);
        originalValuePanel.setBorder(titleOriginalValue);
        add(originalValuePanel);
        originalValuePanel.setLayout(null);
        OriginalValueWindow(originalValuePanel);

        //  PAINEL REGRA DE TRES
        regraTresPanel = new JPanel();
        regraTresPanel.setBounds(10, 390, 330, 180);
        titleRegratres = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(blue),"Regra de três");
        titleRegratres.setTitleFont(titleFont);
        titleRegratres.setTitleJustification(TitledBorder.CENTER);
        regraTresPanel.setBorder(titleRegratres);
        add(regraTresPanel);
        regraTresPanel.setLayout(null);
        regraTresWindow(regraTresPanel);

        //  PAINEL GERAR SENHA
        generatePassPanel = new JPanel();
        generatePassPanel.setBounds(350,390,330,180);
        titleGeneratePass = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE),"Gerar Senha");
        titleGeneratePass.setTitleFont(titleFont);
        titleGeneratePass.setTitleJustification(TitledBorder.CENTER);
        generatePassPanel.setBorder(titleGeneratePass);
        add(generatePassPanel);
        generatePassPanel.setLayout(null);
        generatePassWindow(generatePassPanel);
    }

    // ------ DESCONTO -----
    public void CalcularDescontoWindow(JPanel panel){

        lblDescInicial = new JLabel("Valor Inicial R$");
        lblDescInicial.setBounds(10, 35, 100, 20);
        panel.add(lblDescInicial);
        lblDescInicial.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtDescInicial = new JTextField();
        txtDescInicial.setBounds(120, 35, 118, 22);
        panel.add(txtDescInicial);

        lblDesc = new JLabel("% Desconto");
        lblDesc.setBounds(10, 70, 100, 20);
        panel.add(lblDesc);
        lblDesc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtDesc = new JTextField();
        txtDesc.setBounds(120, 70, 118, 22);
        panel.add(txtDesc);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 70, 100, 20);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE); // Cor azul como na foto
        panel.add(lblSimboloPerc);

        lblResultadoDesc = new JLabel("Resultado:");
        lblResultadoDesc.setBounds(10, 145, 100, 22);
        panel.add(lblResultadoDesc);

        txtResultadoDesc = new JTextField();
        txtResultadoDesc.setBounds(120, 145, 118, 22);
        txtResultadoDesc.setEditable(false);
        panel.add(txtResultadoDesc);

        btnDiscount = new JButton("Calcular");
        btnDiscount.setBounds(120, 105, 118, 30);
        btnDiscount.addActionListener((ActionEvent e) ->{
            try{
                int a = Integer.parseInt(txtDescInicial.getText());
                int b = Integer.parseInt(txtDesc.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Valor Inicial' precisa ser diferente de 0");
                }
                else{
                    double resultado = MathUtils.aplicarDesconto(a, b);
                    txtResultadoDesc.setText(String.valueOf(resultado));
                }
                }
                catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
                }
        });

        panel.add(btnDiscount);
    }

    // ------ ACRESCIMO -----
    public void CalcularAcrescimoWindow(JPanel panel){

        lblIncrInicial = new JLabel("Valor Inicial R$");
        lblIncrInicial.setBounds(28, 35, 100, 20);
        panel.add(lblIncrInicial);
        lblIncrInicial.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtIncrInicial = new JTextField();
        txtIncrInicial.setBounds(120, 35, 118, 22);
        panel.add(txtIncrInicial);

        lblIncr = new JLabel("% Acréscimo");
        lblIncr.setBounds(42, 70, 100, 20);
        panel.add(lblIncr);
        lblIncr.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtIncr = new JTextField();
        txtIncr.setBounds(120, 70, 118, 22);
        panel.add(txtIncr);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 70, 100, 20);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE);
        panel.add(lblSimboloPerc);

        lblResultIncr = new JLabel("Resultado:");
        lblResultIncr.setBounds(10, 145, 100, 22);
        panel.add(lblResultIncr);

        txtResultIncr = new JTextField();
        txtResultIncr.setBounds(120, 145, 118, 22);
        txtResultIncr.setEditable(false);
        panel.add(txtResultIncr);

        btnIncrease = new JButton("Calcular");
        btnIncrease.setBounds(120, 105, 118, 30);
        btnIncrease.addActionListener((ActionEvent e) ->{
            try{
                int a = Integer.parseInt(txtIncrInicial.getText());
                int b = Integer.parseInt(txtIncr.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Valor Inicial' precisa ser diferente de 0");
                }
                else{
                    double resultado = MathUtils.aplicarAcrescimo(a, b);
                    txtResultIncr.setText(String.format("%.2f", resultado));
                }
            }
            catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });

        panel.add(btnIncrease);

    }

    // ------ AMOSTRAGEM 1 -----
    public void CalcularSamplingWindow(JPanel panel) {
        lblSampTotal = new JLabel("Total");
        lblSampTotal.setBounds(87, 35, 300, 20);
        panel.add(lblSampTotal);
        lblSampTotal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtSampTotal = new JTextField();
        txtSampTotal.setBounds(120,36,118,22);
        panel.add(txtSampTotal);

        lblSampPorc = new JLabel("Porcentagem");
        lblSampPorc.setBounds(38,70,300,20);
        panel.add(lblSampPorc);
        lblSampPorc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtSampPorc = new JTextField();
        txtSampPorc.setBounds(120, 70, 118, 22);
        panel.add(txtSampPorc);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 70, 300, 20);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE); // Cor azul como na foto
        panel.add(lblSimboloPerc);

        lblSampCorrespondeSamp = new JLabel("Corresponde a");
        lblSampCorrespondeSamp.setBounds(32,145,118,22);
        panel.add(lblSampCorrespondeSamp);
        lblSampCorrespondeSamp.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtCorrespondeSamp = new JTextField();
        txtCorrespondeSamp.setBounds(120, 145, 118, 22);
        panel.add(txtCorrespondeSamp);

        btnSampling = new JButton("Calcular");
        btnSampling.setBounds(120,105,118,30);
        btnSampling.addActionListener((ActionEvent e) -> {
            try {
                int a = Integer.parseInt(txtSampTotal.getText());
                int b = Integer.parseInt(txtSampPorc.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Total' precisa ser diferente de 0");
                }
                else{
                    double resultado = MathUtils.amostragem(a, b);
                    txtCorrespondeSamp.setText(String.valueOf(resultado));
                }
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });
        panel.add(btnSampling);
}
    // AMOSTRAGEM 2
    public void CalcularPercentage (JPanel panel) {
        lblPercTotal = new JLabel("Total");
        lblPercTotal.setBounds(86, 35, 300, 20);
        panel.add(lblPercTotal);
        lblPercTotal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtPercTotal = new JTextField();
        txtPercTotal.setBounds(120,36,118,22);
        panel.add(txtPercTotal);

        lblPart = new JLabel("Parte");
        lblPart.setBounds(86,70,300,20);
        panel.add(lblPart);
        lblPart.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtPart = new JTextField();
        txtPart.setBounds(117, 70, 120, 22);
        panel.add(txtPart);

        lblCorrespondePerc = new JLabel("Corresponde a");
        lblCorrespondePerc.setBounds(27,145,118,22);
        panel.add(lblCorrespondePerc);
        lblCorrespondePerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtCorrespondePerc = new JTextField();
        txtCorrespondePerc.setBounds(120, 145, 118, 22);
        panel.add(txtCorrespondePerc);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 145, 20, 22);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE);
        panel.add(lblSimboloPerc);

        btnPercentage = new JButton("Calcular");
        btnPercentage.setBounds(120,105,118,30);
        btnPercentage.addActionListener((ActionEvent e) -> {
            try {
                int a = Integer.parseInt(txtPercTotal.getText());
                int b = Integer.parseInt(txtPart.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Total' precisa ser diferente de 0");
                }
                else{
                    double resultado = MathUtils.calcularPorcentagem(a, b);
                    txtCorrespondePerc.setText(String.format("%.2f", resultado));
                }
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });
        panel.add(btnPercentage);
    }

    // VALOR ERA A E PAGUEI B, QUAL DESCONTO
    public void PercentChangeWindow(JPanel panel){
        PercentChange percentChange = new PercentChange();

        lblOriginalValue = new JLabel("Valor Original");
        lblOriginalValue.setBounds(10, 35, 100, 20);
        panel.add(lblOriginalValue);
        lblOriginalValue.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtOriginalValue = new JTextField();
        txtOriginalValue.setBounds(120, 35, 118, 22);
        panel.add(txtOriginalValue);

        lblDiscountPrice = new JLabel("Valor c/ desconto");
        lblDiscountPrice.setBounds(10, 70, 100, 20);
        panel.add(lblDiscountPrice);
        lblDiscountPrice.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtdiscountPrice = new JTextField();
        txtdiscountPrice.setBounds(120, 70, 118, 22);
        panel.add(txtdiscountPrice);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 145, 20, 22);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE);
        panel.add(lblSimboloPerc);

        lblPercOff = new JLabel("% desconto");
        lblPercOff.setBounds(10, 145, 100, 22);
        panel.add(lblPercOff);

        txtPercOff = new JTextField();
        txtPercOff.setBounds(120, 145, 118, 22);
        txtPercOff.setEditable(false);
        panel.add(txtPercOff);

        btnPercOff = new JButton("Calcular");
        btnPercOff.setBounds(120, 105, 118, 30);
        btnPercOff.addActionListener((ActionEvent e) ->{
            try{
                int a = Integer.parseInt(txtOriginalValue.getText());
                int b = Integer.parseInt(txtdiscountPrice.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Valor Original' precisa ser diferente de 0");
                }
                else{
                    double resultado = percentChange.Result(a, b);
                    txtPercOff.setText(String.format("%.2f", resultado));
                }
            }
            catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });

        panel.add(btnPercOff);
    }

    //  VARIAÇAO DELTA
    public void DeltaVariationWindow(JPanel panel){
        Delta delta = new Delta();

        lblDeltaInicial = new JLabel("Valor Inicial");
        lblDeltaInicial.setBounds(10, 35, 100, 20);
        panel.add(lblDeltaInicial);
        lblDeltaInicial.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtDeltaInicial = new JTextField();
        txtDeltaInicial.setBounds(120, 35, 118, 22);
        panel.add(txtDeltaInicial);

        lblDeltaFinal = new JLabel("Valor final");
        lblDeltaFinal.setBounds(10, 70, 100, 20);
        panel.add(lblDeltaFinal);
        lblDeltaFinal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtDeltaFinal = new JTextField();
        txtDeltaFinal.setBounds(120, 70, 118, 22);
        panel.add(txtDeltaFinal);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 145, 20, 22);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE);
        panel.add(lblSimboloPerc);

        lblDeltaDiff = new JLabel("Diferença %");
        lblDeltaDiff.setBounds(10, 145, 100, 22);
        panel.add(lblDeltaDiff);

        txtDeltaDiff = new JTextField();
        txtDeltaDiff.setBounds(120, 145, 118, 22);
        txtDeltaDiff.setEditable(false);
        panel.add(txtDeltaDiff);

        btnDelta = new JButton("Calcular");
        btnDelta.setBounds(120, 105, 118, 30);
        btnDelta.addActionListener((ActionEvent e) ->{
            try{
                int a = Integer.parseInt(txtDeltaInicial.getText());
                int b = Integer.parseInt(txtDeltaFinal.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Valor Inicial' precisa ser diferente de 0");
                }
                else{
                    double resultado = delta.Diferenca(a, b);
                    txtDeltaDiff.setText(String.format("%.2f", resultado));
                }
            }
            catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });

        panel.add(btnDelta);
    }

    //  QUAL ERA VALOR ORIGINAL
    public void OriginalValueWindow(JPanel panel){
        OriginalValue originalValue = new OriginalValue();

        lblFinalValue = new JLabel("Valor Final R$");
        lblFinalValue.setBounds(10, 35, 100, 20);
        panel.add(lblFinalValue);
        lblFinalValue.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtFinalValue = new JTextField();
        txtFinalValue.setBounds(120, 35, 118, 22);
        panel.add(txtFinalValue);

        lblDiscValue = new JLabel("% Desconto");
        lblDiscValue.setBounds(10, 70, 100, 20);
        panel.add(lblDiscValue);
        lblDiscValue.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtDiscValue = new JTextField();
        txtDiscValue.setBounds(120, 70, 118, 22);
        panel.add(txtDiscValue);

        JLabel lblSimboloPerc = new JLabel("%");
        lblSimboloPerc.setBounds(242, 70, 100, 20);
        lblSimboloPerc.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        lblSimboloPerc.setForeground(Color.BLUE);
        panel.add(lblSimboloPerc);

        lblInicialValue = new JLabel("valor Inicial");
        lblInicialValue.setBounds(10, 145, 100, 22);
        panel.add(lblInicialValue);

        txtInicialValueResult = new JTextField();
        txtInicialValueResult.setBounds(120, 145, 118, 22);
        txtInicialValueResult.setEditable(false);
        panel.add(txtInicialValueResult);

        btnOriginal = new JButton("Calcular");
        btnOriginal.setBounds(120, 105, 118, 30);
        btnOriginal.addActionListener((ActionEvent e) ->{
            try{
                int a = Integer.parseInt(txtFinalValue.getText());
                int b = Integer.parseInt(txtDiscValue.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'Valor Final' precisa ser diferente de 0");
                }
                else{
                    double resultado = originalValue.ValorOriginal(a, b);
                    txtInicialValueResult.setText(String.format("%.2f", resultado));
                }
            }
            catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Insira apenas números válidos");
            }
        });

        panel.add(btnOriginal);
    }

    //  REGRA DE TRÊS
    public void regraTresWindow(JPanel panel){
        lblA = new JLabel("a:");
        lblA.setBounds(17, 35, 300, 20);
        panel.add(lblA);
        lblA.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtA = new JTextField();
        txtA.setBounds(30, 35, 100, 20);
        panel.add(txtA);

        lblB = new JLabel("b:");
        lblB.setBounds(17, 60, 300, 20);
        panel.add(lblB);
        lblB.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtB = new JTextField();
        txtB.setBounds(30, 60, 100, 20);
        panel.add(txtB);

        lblR1 = new JLabel("R1:");
        lblR1.setBounds(145, 35, 300, 20);
        panel.add(lblR1);
        lblR1.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtR1 = new JTextField();
        txtR1.setBounds(167, 35, 100, 20);
        panel.add(txtR1);

        lblR2 = new JLabel("R2:");
        lblR2.setBounds(145, 60, 300, 20);
        panel.add(lblR2);
        lblR2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

        txtR2 = new JTextField();
        txtR2.setBounds(167, 60, 100, 20);
        panel.add(txtR2);

        btnRegraTres = new JButton(new AbstractAction("Calcular") {
            public void actionPerformed(ActionEvent e){
                int a = Integer.parseInt(txtA.getText());
                int b = Integer.parseInt(txtB.getText());
                int R1 = Integer.parseInt(txtR1.getText());

                if(a == 0){
                    JOptionPane.showMessageDialog(null, "'a' precisa ser diferente de 0");
                }
                else{
                    double resultado = MathUtils.regraTres(a, b, R1);
                    txtR2.setText(String.format("%.2f", resultado));

                }
            }
        });
        btnRegraTres.setBounds(90, 90, 100, 25);
        panel.add(btnRegraTres);
    }

    //  GERADOR DE SENHA
    public void generatePassWindow(JPanel panel){
    Password password = new Password();

    lblLowercase = new JLabel("Minúscula");
    lblLowercase.setBounds(37, 35, 100, 20);
    panel.add(lblLowercase);
    lblLowercase.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

    checkLowercase = new JCheckBox();
    checkLowercase.setBounds(17,35,20,20);
    panel.add(checkLowercase);

    lblUppercase = new JLabel("Maiúscula");
    lblUppercase.setBounds(37, 55, 100, 20);
    panel.add(lblUppercase);
    lblUppercase.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

    checkUppercase = new JCheckBox();
    checkUppercase.setBounds(17, 55, 20, 20);
    panel.add(checkUppercase);

    lblSpecialChar = new JLabel("Símbolos");
    lblSpecialChar.setBounds(127, 35, 100, 20);
    panel.add(lblSpecialChar);
    lblSpecialChar.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

    checkSpecialChar = new JCheckBox();
    checkSpecialChar.setBounds(107,35,20,20);
    panel.add(checkSpecialChar);


    lblNum = new JLabel("Números");
    lblNum.setBounds(127, 55, 100, 20);
    panel.add(lblNum);
    lblNum.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));

    checkNum = new JCheckBox();
    checkNum.setBounds(107,55,20,20);
    panel.add(checkNum);

    spinnerQtdCharNum = new SpinnerNumberModel(8,6,50,1);
    spinnerNumChar = new JSpinner(spinnerQtdCharNum);
    spinnerNumChar.setBounds(20,85,52,20);
    panel.add(spinnerNumChar);

    txtPass = new JTextField();
    txtPass.setBounds(18, 115, 165, 25);
    panel.add(txtPass);

    btnGeneratePass = new JButton(new AbstractAction("Gerar") {
        public void actionPerformed(ActionEvent e) {
            if(checkLowercase.isSelected() == false && checkUppercase.isSelected() == false && checkSpecialChar.isSelected() == false && checkNum.isSelected() == false){
                JOptionPane.showMessageDialog(null, "Por favor, selecione pelo menos 1 das opções");
            }
            else{
                StringBuilder pass = password.generatePassword(checkLowercase.isSelected(), checkUppercase.isSelected(), checkSpecialChar.isSelected(), checkNum.isSelected(), (int) spinnerNumChar.getValue());
                txtPass.setText(String.valueOf(pass));
            }
        }
    });
    btnGeneratePass.setBounds(82,85,100,20);
    panel.add(btnGeneratePass);
    }
    }




