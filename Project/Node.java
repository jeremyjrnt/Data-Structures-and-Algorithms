enum Color {
    red, black
}
/**
 * Represents a node in a Red-Black Tree.
 */
class Node {
    private Color color;
    private RunnerID info;
    private Node left, right, parent;
    private final TreeRedBlack otherTree;
    int size;

     Node(RunnerID o) {
        color = Color.black;
        info = o;
        left = right = parent = null;
        otherTree = null;
    }

    Node(RunnerID o, Color c, Node g, Node d, Node p, TreeRedBlack otherTree) {
        color = c;
        info = o;
        left = g;
        right = d;
        parent = p;
        this.otherTree = otherTree;
    }


    /**
     * Checks if the current node is a sentinel node.
     * 
     * @return true if the node is a sentinel node, false otherwise.
     */
    public boolean isSentinel() {
        return this == TreeRedBlack.sentinel;
    }

    /**
     * Returns the RunnerID associated with this Node.
     *
     * @return the RunnerID associated with this Node
     */
    public RunnerID getInfo(){
         return this.info;
    }

    /**
     * Returns the color of the node.
     *
     * @return the color of the node
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns the size of the node.
     *
     * @return the size of the node
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the right child node.
     * 
     * @return the right child node
     */
    public Node getRight() {
        return right;
    }
    

    /**
     * Returns the left child of this node.
     *
     * @return the left child of this node
     */
    public Node getLeft() {
        return left;
    }

    /**
     * Returns the parent of this node.
     *
     * @return the parent of this node
     */
    public Node getParent() {
        return parent;
    }

    /**
     * Returns the other tree of this node.
     *
     * @return the other tree of this node
     */
    public TreeRedBlack getOtherTree() {
        return otherTree;
    }

    /**
     * Sets the color of the node.
     *
     * @param color the color to set
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Sets the right child of this node.
     *
     * @param right the right child to set
     */
    public void setRight(Node right) {
        this.right = right;
    }

    /**
     * Sets the left child of this node.
     *
     * @param left the left child to set
     */
    public void setLeft(Node left) {
        this.left = left;
    }


    /**
     * Sets the parent of this node.
     *
     * @param parent the parent to set
     */
    public void setParent(Node parent) {
        this.parent = parent;
    }


    /**
     * Sets the size of this node.
     *
     * @param size the size of this node
     */
    public void setSize(int size) {
        this.size = size;
    }


    /**
     * Sets the RunnerID of this node.
     *
     * @param info the RunnerID of this node
     */
    public void setInfo(RunnerID info) {
        this.info = info;
    }
}