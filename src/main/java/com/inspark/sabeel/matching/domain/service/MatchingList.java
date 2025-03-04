package com.inspark.sabeel.matching.domain.service;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MatchingList<T> {

  List<T> content;
  private int totalCount;
  private int exactMatchCount;
}
