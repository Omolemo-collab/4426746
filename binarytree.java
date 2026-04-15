
class BinaryTree<E>{
    int size;
    BinaryTreeNode <E> root;

    public   BinaryTree() {
        this.size =  0 ;
        this.root = null ;
    }
    public void insert  (E value) {
        root  = insertRec(root, value) ;  
}