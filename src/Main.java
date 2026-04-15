void main() {
    Persona p1 = new Persona('M', "Miguel", 20);
    Persona p2 = new Persona('F', "Ana", 22);
    Persona p3 = new Persona('M', "Carlos", 25);
    Persona p4 = new Persona('F', "Laura", 19);
    Persona p5 = new Persona('M', "Juan", 30);
    Persona p6 = new Persona('F', "Juan", 25);
    Persona p7 = new Persona('M', "Pedro", 28);
    Persona p8 = new Persona('F', "Pedro", 28);
    Persona p9 = new Persona('F', "Ana", 20);
    Persona p10 = new Persona('M', "Ana", 20);
    Persona p11 = new Persona('F', "Carlos", 25);
    Persona p12 = new Persona('M', "Carlos", 25);


    Persona[] personas = {
            p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12
    };


    InsertionSort.insertionSort(personas);
    System.out.println(Arrays.toString(personas));

    SelectionSort.selectionSort(personas);
    System.out.println(Arrays.toString(personas));

    BubbleSort.bubbleSort(personas);
    System.out.println(Arrays.toString(personas));
}