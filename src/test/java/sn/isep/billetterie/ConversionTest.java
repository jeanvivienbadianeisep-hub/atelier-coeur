package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class ConversionTest {
private final Conversion conversion= new Conversion();
@Test
public void O_francs_en_euros(){
    double conv = conversion.enEuros(6);
    assertThat(conv).isEqualTo(0);
}
@Test
public void _655_957_francs_en_euros(){
    double conv = conversion.enEuros(655957);
    assertThat(conv).isEqualTo(1000);
}
@Test
public void _1000_francs_en_euros(){
    double conv = conversion.enEuros(1000);
    assertThat(conv).isEqualTo(1.5245);
}
}
