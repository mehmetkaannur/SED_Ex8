package Q2;

import org.jmock.Expectations;
import org.jmock.integration.junit4.JUnitRuleMockery;
import org.junit.Rule;
import org.junit.Test;

import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

public class CardCheckerTest {

  @Rule
  public JUnitRuleMockery context = new JUnitRuleMockery();

  CardChecker checker = new CardChecker();
  Observer observer = context.mock(Observer.class);

  @Test
  public void canCardCheckerValidateCorrectly() {
    assertTrue(checker.validate("111111111111"));
  }

  @Test
  public void canAddOrDeleteObservers() {
    assertThat(checker.getObserverCount(), is(0));
    checker.addObservers(observer);
    assertThat(checker.getObserverCount(), is(1));
    checker.removeObservers(observer);
    assertThat(checker.getObserverCount(), is(0));
  }

  @Test
  public void canNotifyObservers() {

    context.checking(new Expectations() {{
      exactly(1).of(observer).update();
    }});
    checker.addObservers(observer);
    checker.notifyObservers();
  }

}
