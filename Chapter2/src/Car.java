public class Car {
   int yaş = 5,  ayna = 2;

   long serinumarası = 232334534L;
   short üretimsırası = 2;
   String seriüretimnumarası = (int)serinumarası +""+ (byte) üretimsırası ;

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

    void getSeriüretimnumarası(){
        System.out.println("Seri Üretim Numarası: " + seriüretimnumarası);
    }

  void getAynaSayısı(){
      System.out.println("Ayna Sayısı: "+ ayna);
  }
 void getTekerlekSayısı(){
     System.out.println("Tekerlek Sayısı: " + tekerlekSayısı.intValue());
 }
    void getSloganAt(){
        System.out.println(slogan);
    }


}
