package ma.enset.composite;

public class Main {
    public static void main(String[] args) {
        Folder racine = new Folder("C:");

        Folder documents = new Folder("Documents");
        documents.addComponent(new File("cv.pdf", 120));
        documents.addComponent(new File("rapport.docx", 300));

        Folder projets = new Folder("Projets");
        projets.addComponent(new File("Main.java", 4));
        projets.addComponent(new File("pom.xml", 2));

        Folder images = new Folder("Images");
        images.addComponent(new File("photo.png", 850));

        documents.addComponent(projets);   // dossier dans un dossier
        racine.addComponent(documents);
        racine.addComponent(images);
        racine.addComponent(new File("notes.txt", 10));

        System.out.println("===== Arborescence =====");
        racine.print("");

        System.out.println("\n===== Taille totale de " + racine.getName() + " : " + racine.getSize() + " Ko =====");

        System.out.println("\n===== Après suppression du dossier Images =====");
        racine.removeComponent(images);
        racine.print("");
    }
}