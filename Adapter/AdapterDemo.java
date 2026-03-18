import java.util.Map;
import java.util.LinkedHashMap;

interface JSONService {
    String sendJSON(Map<String, Object> data);
}

class XMLService {
    public String sendXML(String xml) {
        return "Processed XML root: " + extractRoot(xml);
    }
    private String extractRoot(String xml) {
        int a = xml.indexOf('<');
        int b = xml.indexOf('>', a+1);
        if (a>=0 && b> a) return xml.substring(a+1, b);
        return "unknown";
    }
}

class JSONToXMLAdapter implements JSONService {
    private XMLService xmlService;
    public JSONToXMLAdapter(XMLService xmlService) { this.xmlService = xmlService; }

    private String mapToXml(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("<root>");
        for (Map.Entry<String, Object> e : map.entrySet()) {
            sb.append('<').append(e.getKey()).append('>');
            sb.append(e.getValue());
            sb.append("</").append(e.getKey()).append('>');
        }
        sb.append("</root>");
        return sb.toString();
    }

    @Override
    public String sendJSON(Map<String, Object> data) {
        String xml = mapToXml(data);
        return xmlService.sendXML(xml);
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        XMLService xmlService = new XMLService();
        JSONService adapter = new JSONToXMLAdapter(xmlService);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("name", "Alice");
        data.put("age", 30);
        System.out.println(adapter.sendJSON(data));
    }
}
