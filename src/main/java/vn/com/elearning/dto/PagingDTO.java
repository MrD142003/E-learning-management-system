package vn.com.elearning.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PagingDTO<T> {

    List<T> listDTO;

    int page;

    int totalPage;

    int size;

    int numElement;

    long totalElement;

    boolean isFirst;

    boolean isLast;

}
