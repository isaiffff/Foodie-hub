import java.nio.file.*;import java.nio.charset.StandardCharsets;import java.io.*;import java.util.*;
public class OrderStore {
 private final Path path; public OrderStore(Path path){this.path=path;}
 public List<Order> load() throws IOException {List<Order> orders=new ArrayList<>();if(Files.exists(path))for(String line:Files.readAllLines(path,StandardCharsets.UTF_8))if(!line.trim().isEmpty())orders.add(Order.decode(line));return orders;}
 public void save(Order order) throws IOException {Files.createDirectories(path.toAbsolutePath().getParent());Files.write(path,Collections.singletonList(order.encode()),StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);}
}
