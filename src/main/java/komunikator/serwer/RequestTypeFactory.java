package komunikator.serwer;

import com.fasterxml.jackson.databind.ObjectMapper;
import komunikator.klient.model.request.NewMessage;

import java.io.IOException;

public class RequestTypeFactory {


    public static RequestType getRequestType(TaskIdDTO taskIdDTO, String data) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        switch (taskIdDTO.getTaskId()) {
            case TaskId.SEND_MESSAGE -> {
                return objectMapper.readValue(data, NewMessage.class);
            }
            case TaskId.AUTHORIZE -> {
                return objectMapper.readValue(data, Credentials.class);
            }
            default -> throw new IllegalArgumentException();
        }
    }
}
