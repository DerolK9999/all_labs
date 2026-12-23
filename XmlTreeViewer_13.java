import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.awt.*;
import java.io.StringReader;

public class XmlTreeViewer_13 extends JFrame {

    public XmlTreeViewer_13(String xmlContent) throws Exception {
        setTitle("Просмотр XML в JTree");
        setSize(450, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new InputSource(new StringReader(xmlContent)));
        doc.getDocumentElement().normalize();

        DefaultMutableTreeNode rootNode = buildTreeNode(doc.getDocumentElement());
        JTree tree = new JTree(rootNode);

        // Раскрываем все узлы дерева для наглядности
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }

        add(new JScrollPane(tree), BorderLayout.CENTER);
    }

    private DefaultMutableTreeNode buildTreeNode(Node xmlNode) {
        DefaultMutableTreeNode treeNode = new DefaultMutableTreeNode(xmlNode.getNodeName());
        NodeList children = xmlNode.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                treeNode.add(buildTreeNode(child));
            } else if (child.getNodeType() == Node.TEXT_NODE) {
                String text = child.getTextContent().trim();
                if (!text.isEmpty()) {
                    treeNode.add(new DefaultMutableTreeNode(text));
                }
            }
        }
        return treeNode;
    }

    public static void main(String[] args) {
        String sampleXml = """
                <university>
                    <faculty_1>
                        <name>Факультет информационных технологий</name>
                        <group>ИВТ-21</group>
                    </faculty_1>
                    <faculty_2>
                        <name>Физико-математический факультет</name>
                        <group>ПМ-11</group>
                    </faculty_2>
                </university>
                """;

        SwingUtilities.invokeLater(() -> {
            try {
                new XmlTreeViewer_13(sampleXml).setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}