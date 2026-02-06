public class Document {
  private String owner; public Document() { this.owner = "none"; }
  public Document(String owner) {this.owner = owner;  }
  public void printOwner() { System.out.println(owner); }
}
