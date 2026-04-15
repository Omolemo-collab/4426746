
 
class BinaryTreeNode<E>{
    private E value ;
    private BinaryTreeNode <E> left ;
    private BinaryTreeNode<E>  right ;
    public BinaryTreeNode(E value) {
        this.value = value ;
        this.left = null ;
        this.right = null ;
    }
    public E getValue() {
        return value ;
    }
    public void setValue(E value) {
        this.value = value ; 
}
