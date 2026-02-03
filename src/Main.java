//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("hello world");
    int[] temps = {32, 25, 27, 40, 45};
    int total = 0;

    for (int i = 0; i < temps.length; i++) {
        total =total + temps[i];
    }

    double avg = total/5.0;
    System.out.println(avg);



}