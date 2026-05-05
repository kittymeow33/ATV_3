package ejbs; // Certifique-se de que o arquivo está na pasta src/main/java/ejbs/

import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;

@MessageDriven(activationConfig = {
    @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/SimpleQueue"),
    @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue")
})
public class Mensageiro001 implements MessageListener {

    public Mensageiro001() {
    }

    @Override
    public void onMessage(Message message) {
        try {
            // O MDB recebe a mensagem e imprime no log do Glassfish
            if (message instanceof TextMessage) {
                System.out.println("Mensagem enviada: " + ((TextMessage) message).getText());
            }
        } catch (JMSException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }
}