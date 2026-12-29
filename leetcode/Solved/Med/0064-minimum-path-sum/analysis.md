# Analysis

| Item | Value |
|------|-------|
| Submitted | 2026. 12. 29. 오후 2:09:10 |
| Language | java |
| Runtime | 4 ms (Beats 68.9%) |
| Memory | 50.1 MB (Beats 13.4%) |

## Submission

[View on LeetCode](https://leetcode.com/problems/minimum-path-sum/submissions/)

## Code Review

**1. 시간 복잡도**  
- **O(rows × cols)**  
  - 전체 그리드를 한 번씩 순회하면서 `dp` 배열을 채우므로 행·열 각각을 한 번씩 방문한다.  

**2. 공간 복잡도**  
- **O(rows × cols)**  
  - `dp` 라는 2차원 배열을 동일한 크기로 추가로 사용한다. 입력 `grid` 외에 추가적인 메모리를 행·열 크기만큼 차지한다.  

**3. 풀이 접근법**  
- **동적 프로그래밍 (DP)**  
  - `dp[i][j]` 를 (0,0) → (i,j) 까지의 최소 경로 합으로 정의하고, 위쪽(`dp[i‑1][j]`)과 왼쪽(`dp[i][j‑1]`) 중 작은 값을 선택해 현재 셀 값을 더한다.  
  - 초기값은 첫 행·첫 열을 누적 합으로 채워서 경계 조건을 처리한다.  

**4. 잘된 점**  
- **명확한 초기화**: 첫 행·첫 열을 별도 루프로 초기화해 경계 조건을 깔끔히 처리했다.  
- **가독성**: 변수명(`rows`, `cols`, `dp`)이 직관적이며, 로직이 단계별로 구분돼 읽기 쉽다.  
- **정확한 DP 전이**: `Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j]` 로 올바른 최소값을 계산한다.  

**5. 개선 사항**  
- **공간 최적화**: 현재 구현은 `O(rows × cols)` 공간을 사용하지만, 각 단계에서 바로 위와 왼쪽 값만 필요하므로 1차원 배열으로 압축 가능하다.  
  ```java
  int[] dp = new int[cols];
  dp[0] = grid[0][0];
  // 첫 행 초기화
  for (int j = 1; j < cols; j++) dp[j] = dp[j-1] + grid[0][j];
  // 이후 행 순회
  for (int i = 1; i < rows; i++) {
      dp[0] += grid[i][0];               // 첫 열 누적
      for (int j = 1; j < cols; j++) {
          dp[j] = Math.min(dp[j], dp[j-1]) + grid[i][j];
      }
  }
  return dp[cols-1];
  ```
  - 이렇게 하면 **O(cols)** 혹은 **O(rows)** (작은 쪽) 공간으로 감소한다.  
- **입력 검증**: `grid` 가 비어 있거나 `grid[0]` 이 null인 경우를 방어적으로 처리하면 더 견고해진다.  
- **코드 간결화**: `rows`·`cols` 선언 후 바로 `int[][] dp = new int[rows][cols];` 대신 `int[][] dp = new int[grid.length][grid[0].length];` 로 한 줄에 선언해도 무방하다(가독성은 개인 취향).  

전반적으로 올바른 DP 풀이이며, 공간을 1차원으로 줄이면 메모리 사용량을 크게 개선할 수 있다.
