package com.icecreamhead.adventofcode.twentytwentysix.q4;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PerilousPierTest {

  private final PerilousPier underTest = new PerilousPier();


  @Test
  void minimumInstructions() {
    assertThat(underTest.minimumInstructions("""
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???""")).isEqualTo(16);
  }

  @Test
  void matcherTest() {
    assertThat(PerilousPier.matches("rgbrgbrgbrgb", "b?gbr???")).isTrue();
    assertThat(PerilousPier.matches("rgbrgbrgbrgb", "b?gbr??r")).isTrue();
    assertThat(PerilousPier.matches("rgbrgbrgbrgb", "b?gbr??g")).isFalse();
    assertThat(PerilousPier.matches("rgbrgbrgbrgb", "b?gbr??b")).isFalse();
    assertThat(PerilousPier.matches("rgbrgbrgbrgb", "b?gbr??o")).isFalse();
  }
}