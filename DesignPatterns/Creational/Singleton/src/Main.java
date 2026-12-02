import service.SingletonClass;

void main() {
    SingletonClass instance = SingletonClass.getInstance();
    System.out.println(instance.getSomeField());
}
