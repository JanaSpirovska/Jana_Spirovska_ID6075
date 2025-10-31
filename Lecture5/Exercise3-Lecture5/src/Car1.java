public class Car1 {
    private String model;
    private int year;

    public Car1(String model, int year) {
        this.model = model;
        this.year = year;
    }

    @Override
    public boolean equals(Object object) {
      if(object == this) {
          return true;
      }
      if (object == null || object.getClass().equals(this.getClass())) {
             return false;
      }

      Car1 car = (Car1) object;
      return(car.model.equals(this.model)) &&
              car.year == year;
    }

    @Override
    public String toString() {
        return "Model: " + model + ", year" + year;
    }


}
