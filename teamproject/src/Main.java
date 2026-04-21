import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.awt.event.*;

public class Main {
    JFrame frame;
    JTable table;
    DefaultTableModel tableModel;
    ReviewManager manager;

    JTextField titleField;
    JTextField ratingField;
    JTextField priceField;
    JLabel statusLabel;
    JTextArea contentArea;

    void cleanForm(){
        titleField.setText("");
        priceField.setText("");
        ratingField.setText("");
        contentArea.setText("");
        table.clearSelection();
    }

    public Main(){
        manager = new ReviewManager();

        frame = new JFrame("카페 고객 리뷰 관리 프로그램");
        frame.setSize(750, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel guideLabel = new JLabel("메뉴 정보 입력 → [추가하기] / 목록에서 행 클릭 → [수정하기] [삭제하기]");
        frame.add(guideLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("리뷰 입력"));

        formPanel.add(new JLabel("메뉴 이름"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("가격 (원)"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("별점 (1~5)"));
        ratingField = new JTextField();
        formPanel.add(ratingField);

        formPanel.add(new JLabel("고객 후기"));
        contentArea = new JTextArea(3, 20);
        formPanel.add(new JScrollPane(contentArea));

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("추가하기");
        JButton updateButton = new JButton("수정하기");
        JButton deleteButton = new JButton("삭제하기");
        JButton clearButton = new JButton("입력칸 비우기");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.add(new JLabel(""));
        formPanel.add(buttonPanel);

        String[] columnNames = {"번호", "메뉴 이름", "가격", "별점", "고객 후기"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("고객 리뷰 목록"));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(tableScrollPane, BorderLayout.CENTER);
        frame.add(centerPanel, BorderLayout.CENTER);

        statusLabel = new JLabel(" 준비 완료");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        frame.add(statusLabel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent event){
                addReveiw();
            }
        });

        deleteButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent event){
                deleteReveiw();
            }
        });

        updateButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent event){
                updateReveiw();
            }
        });

        clearButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent event){
                cleanForm();
            }
        });

        table.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener(){
            public void valueChanged(javax.swing.event.ListSelectionEvent event){
                int selectdRow = table.getSelectedRow();
                if(selectdRow < 0) return;
                int id = (int)tableModel.getValueAt(selectdRow, 0);
                MenuReview review = manager.getByID(id);
                if(review == null) return;
                titleField.setText(review.getTitle());
                priceField.setText(String.valueOf(review.getPrice()));
                ratingField.setText(String.valueOf(review.getRating()));
                contentArea.setText(review.getContent());
            }
        });

        refrashTable();
        frame.setVisible(true);
    }

    public static void main(String[] args){
        new Main();
    }

    void addReveiw(){
        String title = titleField.getText().trim();
        String content = contentArea.getText().trim();
        int price = 0;
        int rating = 0;
        try {
            price = Integer.parseInt(priceField.getText().trim());
            rating = Integer.parseInt(ratingField.getText().trim());
        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(frame, "가격과 별점은 숫자로 입력하세요.");
            return;
        }

        try {
            manager.createReveiw(title, price, rating, content);
        } catch(InvalidReviewException ex){
            JOptionPane.showMessageDialog(frame, ex.getMessage());
            return;
        }

        refrashTable();
        cleanForm();
    }

    void deleteReveiw(){
        int selectdRow = table.getSelectedRow();
        if(selectdRow < 0){
            JOptionPane.showMessageDialog(frame, "삭제할 리뷰를 먼저 클릭하세요.");
            return;
        }
        int id = (int)tableModel.getValueAt(selectdRow, 0);
        int answer = JOptionPane.showConfirmDialog(frame, "정말 삭제할까요?", "확인", JOptionPane.YES_NO_OPTION);
        if(answer == JOptionPane.YES_OPTION){
            manager.delete(id);
            refrashTable();
            cleanForm();
        }
    }

    void refrashTable(){
        tableModel.setRowCount(0);
        ArrayList<MenuReview> allReveiws = manager.getAll();
        for(int i = 0; i < allReveiws.size(); i++){
            MenuReview review = allReveiws.get(i);
            Object[] rowData = {
                review.getId(),
                review.getTitle(),
                review.getPrice() + "원",
                review.getRating() + "점",
                review.getContent()
            };
            tableModel.addRow(rowData);
        }
        statusLabel.setText(" 총 " + allReveiws.size() + "개 리뷰");
    }

    void updateReveiw(){
        int selectdRow = table.getSelectedRow();
        if(selectdRow < 0){
            JOptionPane.showMessageDialog(frame, "수정할 리뷰를 먼저 클릭하세요.");
            return;
        }
        int id = (int)tableModel.getValueAt(selectdRow, 0);

        String title = titleField.getText().trim();
        String content = contentArea.getText().trim();
        int price = 0;
        int rating = 0;
        try {
            price = Integer.parseInt(priceField.getText().trim());
            rating = Integer.parseInt(ratingField.getText().trim());
        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(frame, "가격과 별점은 숫자로 입력하세요.");
            return;
        }

        try {
            boolean success = manager.updateReveiw(id, title, price, rating, content);
            if(!success){
                JOptionPane.showMessageDialog(frame, "수정 실패");
                return;
            }
        } catch(InvalidReviewException ex){
            JOptionPane.showMessageDialog(frame, ex.getMessage());
            return;
        }

        refrashTable();
        cleanForm();
    }
}
