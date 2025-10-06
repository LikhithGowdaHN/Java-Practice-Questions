    class ComplexNumber {
        double real;
        double imagniary;


        public ComplexNumber(double real,double imagniary){
            this.real=real;
            this.imagniary=imagniary;
        }
        //method to add two complex number
        public ComplexNumber add(ComplexNumber other){
            double newReal=this.real + other.real;
            double newImaginary=this.imagniary + other.imagniary;

            return new ComplexNumber(newReal, newImaginary);
        }

        //method to display the complex number
        public void display(){
            System.out.println(this.real+ "+ "+this.imagniary+"i");
        }

        public static void main(String[] args) {
            ComplexNumber num1=new ComplexNumber(3.5, 2.5);
            ComplexNumber num2=new ComplexNumber(1.5, 2.5);

            ComplexNumber result=num1.add(num2);

            System.out.print("the sum of ");
            num1.display();
            System.out.print(" and ");
            num2.display();

            System.out.print(" is ");
            result.display();


        }
    }


