/**
 * Represents a Red-Black Tree data structure.
 */
class TreeRedBlack {
    static Node sentinel;
    static {
        TreeRedBlack.sentinel = new Node(null);
    }

    private Node root;
    private Node nodeAdded;
    private Node smaller;
    private int numElement;
    private float sumElement;

    /**
     * Constructor represents a Red-Black Tree.
     */
    TreeRedBlack(){
        root = smaller = TreeRedBlack.sentinel;
        numElement = 0;
        sumElement = (float)0.0;
    }


    /**
     * Calculates and returns the average value of the elements in the tree.
     * 
     * @return The average value of the elements in the tree.
     */
    public float getAvg(){
        return this.sumElement/(float)this.numElement;
    }

    /**
     * search a RunnerID in a Red-Black Tree.
     */
    public Node search(RunnerID o) {
        return search(root, o);
    }


    /**
     * Represents a node in a Red-Black Tree.
     */
    private Node search(Node r, RunnerID o) {
        while (!r.isSentinel()) {
            if (o.isSmaller(r.getInfo())) {
                r = r.getLeft();
            } else if (r.getInfo().isSmaller(o)) {
                r = r.getRight();
            } else {
                return r;
            }
        }
        return null;
    }


    /**
     * Returns the rank of a given RunnerID in the Red-Black Tree.
     * The rank represents the number of nodes with smaller RunnerIDs in the tree.
     *
     * @param id the RunnerID to find the rank for
     * @return the rank of the RunnerID in the Red-Black Tree
     */
    public int getRank(RunnerID id) {
        Node current = root;
        int rank = 0;
        while (!current.isSentinel()) {
            if (id.isSmaller(current.getInfo())) {
                current = current.getLeft();
            } else {
                rank += (current.getLeft().isSentinel() ? 0 : current.getLeft().size) + 1;
                if (current.getInfo().isSmaller(id)) {
                    current = current.getRight();
                } else {
                    break;
                }
            }
        }
        return rank;
    }




    /**
     * Adds a runner to the red-black tree.
     * 
     * @param o the RunnerID object to be added
     * @param otherTree the other TreeRedBlack object to be add with
     */
    public void addRunner(RunnerID o, TreeRedBlack otherTree) {
        root = addRunner(o, root, null, otherTree);
        reOrganize(nodeAdded);
        if (this.smaller.isSentinel() || o.isSmaller(this.smaller.getInfo())){
            updateSmaller();
        }
        this.numElement++;
        try {
            this.sumElement +=((RunnerTime)o).getTime();
        } catch (ClassCastException e){
            this.sumElement -= (float)0.0;
        }
    }


    /**
     * Adds a runner to the red-black tree.
     * 
     * @param o the runner ID to be added
     */
    public void addRunner(RunnerID o) {
        addRunner(o,null);
    }

    /**
     * gett the root of a Red-Black Tree.
     */
    public Node getRoot() {
        return root;
    }

    /**
     * return the smaller value in a Red-Black Tree.
     */
    public Node getSmaller() {
        return smaller;
    }

    /**
     * Updates the 'smaller' reference to point to the smallest node in the tree.
     * The 'smaller' reference is used to keep track of the node with the smallest value in the tree.
     * This method traverses the left subtree of the root until it reaches the leftmost node,
     * which is the smallest node in the tree.
     */
    private void updateSmaller() {
        Node current = root;
        if (!current.isSentinel()) {
            while (!current.getLeft().isSentinel()) {
                current = current.getLeft();
            }
        }
        smaller = current;
    }

  /**
     * Adds a runner to the red-black tree.
     * 
     * @param o the runner ID to be added
     */
    private Node addRunner(RunnerID o, Node r, Node p, TreeRedBlack otherTree) {
        if (r.isSentinel()) {
            r = nodeAdded = new Node(o, Color.red, TreeRedBlack.sentinel, TreeRedBlack.sentinel, p, otherTree);
            r.size = 1;
        } else {
            if (o.isSmaller(r.getInfo())) {
                r.setLeft(addRunner(o, r.getLeft(), r, otherTree));
            } else {
                r.setRight(addRunner(o, r.getRight(), r, otherTree));
            }
            r.size = 1 + (r.getLeft().isSentinel() ? 0 : r.getLeft().size) + (r.getRight().isSentinel() ? 0 : r.getRight().size);
        }
        return r;
    }


    /**
     * Performs a left rotation on the specified node in a red-black tree.
     * 
     * @param n the node to perform the left rotation on
     */
    private void rotationLeft(Node n) {
        Node y = n.getRight();
        n.setRight(y.getLeft());
        if (!y.getLeft().isSentinel()) y.getLeft().setParent(n);
        y.setParent(n.getParent());
        if (n.getParent() == null) root = y;
        else if (n.getParent().getLeft() == n) n.getParent().setLeft(y);
        else n.getParent().setRight(y);
        y.setLeft(n);
        n.setParent(y);

        n.size = 1 + (n.getLeft().isSentinel() ? 0 : n.getLeft().size) + (n.getRight().isSentinel() ? 0 : n.getRight().size);
        y.size = 1 + (y.getLeft().isSentinel() ? 0 : y.getLeft().size) + (y.getRight().isSentinel() ? 0 : y.getRight().size);
    }

    /**
     * Performs a right rotation on the specified node in a red-black tree.
     * 
     * @param n the node to perform the rotation on
     */
    private void rotationRight(Node n) {
        Node y = n.getLeft();
        n.setLeft(y.getRight());
        if (!y.getRight().isSentinel()) y.getRight().setParent(n);
        y.setParent(n.getParent());
        if (n.getParent() == null) root = y;
        else if (n.getParent().getRight() == n) n.getParent().setRight(y);
        else n.getParent().setLeft(y);
        y.setRight(n);
        n.setParent(y);

        y.size = 1 + (y.getLeft().isSentinel() ? 0 : y.getLeft().size) + (y.getRight().isSentinel() ? 0 : y.getRight().size);
        n.size = 1 + (n.getLeft().isSentinel() ? 0 : n.getLeft().size) + (n.getRight().isSentinel() ? 0 : n.getRight().size);
    }


    /**
     * Reorganizes the tree after an insertion to maintain the red-black tree properties.
     * 
     * @param n the node to start the reorganization from
     */
    private void reOrganize(Node n){
        while(n != getRoot() && n.getParent().getColor() == Color.red){
            if(n.getParent() == n.getParent().getParent().getLeft()){
                Node y = n.getParent().getParent().getRight();
                if(y.getColor() == Color.red){
                    n.getParent().setColor(Color.black);
                    y.setColor(Color.black);
                    n.getParent().getParent().setColor(Color.red);
                    n = n.getParent().getParent();
                } else{
                    if(n == n.getParent().getRight()){
                        n = n.getParent();
                        rotationLeft(n);
                    }
                    n.getParent().setColor(Color.black);
                    n.getParent().getParent().setColor(Color.red);
                    rotationRight(n.getParent().getParent());
                }
            } else {
                Node y = n.getParent().getParent().getLeft();
                if(y.getColor() == Color.red){
                    n.getParent().setColor(Color.black);
                    y.setColor(Color.black);
                    n.getParent().getParent().setColor(Color.red);
                    n = n.getParent().getParent();
                } else{
                    if(n == n.getParent().getLeft()){
                        n = n.getParent();
                        rotationRight(n);
                    }
                    n.getParent().setColor(Color.black);
                    n.getParent().getParent().setColor(Color.red);
                    rotationLeft(n.getParent().getParent());
                }
            }
        }
        getRoot().setColor(Color.black);
    }



    /**
     * Deletes a runner with the specified RunnerID from the red-black tree.
     * If the runner is found and deleted successfully, the smaller runner will be updated if necessary.
     * Decreases the number of elements in the tree by 1 and updates the sum of elements accordingly.
     *
     * @param o The RunnerID of the runner to be deleted.
     */
    public void deleteRunner(RunnerID o) {
        deleteRunner(root, o);
        if (!o.isSmaller(this.smaller.getInfo()) && !this.smaller.getInfo().isSmaller(o)){
            updateSmaller();
        }
        this.numElement--;
        try {
            this.sumElement -=((RunnerTime)o).getTime();
        } catch (ClassCastException e){
            this.sumElement -= (float)0.0;
        }
    }

    private Node deleteRunner(Node r, RunnerID o) {
        if (r.isSentinel()) return r; // Not found
        if (!o.isSmaller(r.getInfo()) && !r.getInfo().isSmaller(o)) r = deleteRunner(r);
        else if (o.isSmaller(r.getInfo())) deleteRunner(r.getLeft(), o);
        else deleteRunner(r.getRight(), o);
        return r;
    }

    private Node deleteRunner(Node z) {
        Node y, x;
        if (z.getLeft().isSentinel() || z.getRight().isSentinel()) y = z;
        else y = treeSuccessor(z);
        if (!y.getLeft().isSentinel()) x = y.getLeft();
        else x = y.getRight();
        x.setParent(y.getParent());
        if (y.getParent() == null) root = x;
        else if (y == y.getParent().getLeft()) y.getParent().setLeft(x);
        else y.getParent().setRight(x);
        if (y != z) z.setInfo(y.getInfo());
        if (y.getColor() == Color.black) reorganizeDelete(x);

        Node n = x.getParent();
        while (n != null) {
            n.setSize(1 + (n.getLeft().isSentinel() ? 0 : n.getLeft().getSize()) + (n.getRight().isSentinel() ? 0 : n.getRight().getSize()));
            n = n.getParent();
        }
        return y;
    }


    /**
     * Get successor of a node in a Red-Black Tree.
     */
    private Node treeSuccessor(Node x) {
        if (!x.getRight().isSentinel()) return treeMinimum(x.getRight());
        Node y = x.getParent();
        while (!y.isSentinel() && x == y.getRight()) {
            x = y;
            y = x.getParent();
        }
        return y;
    }

    /**
     * Get the minimum node in a Red-Black Tree.
     */
    private Node treeMinimum(Node x) {
        while (!x.getLeft().isSentinel()) x = x.getLeft();
        return x;
    }

    /**
     * Reorganizes the tree after a node deletion to maintain the red-black tree properties.
     * This method is called recursively until the deleted node is either the root or a black node.
     * 
     * @param n the node to be reorganized
     */
    private void reorganizeDelete(Node n) {
        while (n != root && n.getColor() == Color.black) {
            if (n == n.getParent().getLeft()) {
                Node y = n.getParent().getRight();
                if (y.getColor() == Color.red) {
                    y.setColor(Color.black);
                    n.getParent().setColor(Color.red);
                    rotationLeft(n.getParent());
                    y = n.getParent().getRight();
                }
                if (y.getLeft().getColor() == Color.black && y.getRight().getColor() == Color.black) {
                    y.setColor(Color.red);
                    n = n.getParent();
                } else {
                    if (y.getRight().getColor() == Color.black) {
                        y.getLeft().setColor(Color.black);
                        y.setColor(Color.red);
                        rotationRight(y);
                        y = n.getParent().getRight();
                    }
                    y.setColor(n.getParent().getColor());
                    n.getParent().setColor(Color.black);
                    y.getRight().setColor(Color.black);
                    rotationLeft(n.getParent());
                    n = root;
                }
            } else {
                Node y = n.getParent().getLeft();
                if (y.getColor() == Color.red) {
                    y.setColor(Color.black);
                    n.getParent().setColor(Color.red);
                    rotationRight(n.getParent());
                    y = n.getParent().getLeft();
                }
                if (y.getRight().getColor() == Color.black && y.getLeft().getColor() == Color.black) {
                    y.setColor(Color.red);
                    n = n.getParent();
                } else {
                    if (y.getLeft().getColor() == Color.black) {
                        y.getRight().setColor(Color.black);
                        y.setColor(Color.red);
                        rotationLeft(y);
                        y = n.getParent().getLeft();
                    }
                    y.setColor(n.getParent().getColor());
                    n.getParent().setColor(Color.black);
                    y.getLeft().setColor(Color.black);
                    rotationRight(n.getParent());
                    n = root;
                }
            }
        }
        n.setColor(Color.black);
    }

}
