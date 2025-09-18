public class Car {
    int yaş = 5,  ayna = 2;
    Integer tekerlekSayısı = Integer.valueOf(4);
    public Car(){
        yaş = 10;
        System.out.println("Araç şirketi'nin Yapım Sonrası Yaşı: "  + yaş);
    }

    {System.out.println("Araç şirketi'nin Yapım Öncesi Yaşı: " + yaş);}

    String slogan = """
            Araç: \
            Bizim işimiz
            """ ;

  void aynaSayısı(){
      System.out.println(ayna);
  }
 void TekerlekSayısı(){
     System.out.println(tekerlekSayısı);
 }
    void sloganAt(){
        System.out.println(slogan);
    }

}
