# Analysis

| Item | Value |
|------|-------|
| Submitted | 2026. 12. 29. 오후 4:52:20 |
| Language | java |
| Runtime | 3 ms (Beats 52.8%) |
| Memory | 46.1 MB (Beats 21.0%) |

## Submission

[View on LeetCode](https://leetcode.com/problems/total-character-score/submissions/)

## Code Review

**1. 시간 복잡도**  
- 현재 구현은 두 개의 중첩 루프를 사용합니다. 외부 루프는 `charsArr.length` (즉, `limits.length`) 만큼, 내부 루프는 `wordArr.length` 만큼 반복됩니다.  
- 따라서 최악의 경우 시간 복잡도는 **O(N·M)** (N = `chars.length`, M = `word.length`) 입니다.  
- 입력 길이가 비슷하거나 `chars` 가 짧다면 충분히 빠르지만, 두 문자열이 모두 10⁵ 정도로 커지면 비효율적일 수 있습니다.

**2. 공간 복잡도**  
- `wordArr` 와 `charsArr` 두 개의 문자 배열을 추가로 생성하고, 그 외에 별도 자료구조를 사용하지 않습니다.  
- 따라서 **O(N + M)** (N = `word.length`, M = `chars.length`) 의 추가 메모리를 사용합니다.  
- 입력 문자열 자체를 배열로 복사하는 것이 아니라 `charAt` 로 바로 접근한다면 O(1) 로 줄일 수 있습니다.

**3. 풀이 접근법**  
- **그리디 탐색** 형태로, 각 허용 문자(`chars[i]`)에 대해 제한 횟수(`limits[i]`)만큼 `word` 를 순차 탐색하면서 매칭되는 문자를 카운트합니다.  
- 제한 횟수가 소진될 때까지 매칭을 계속하고, 제한을 초과하면 더 이상 카운트하지 않습니다.

**4. 잘된 점**  
- 로직이 직관적이고 구현이 간단합니다.  
- `max` 변수를 사용해 각 문자별 남은 사용 가능 횟수를 관리하는 방식이 명확합니다.  
- `null` 체크나 입력 검증이 필요 없는 가정 하에 깔끔하게 동작합니다.

**5. 개선 사항**  

| 개선 포인트 | 설명 | 기대 효과 |
|------------|------|-----------|
| **문자열 직접 접근** | `char[]` 로 복사하는 대신 `word.charAt(j)`, `chars.charAt(i)` 를 사용하면 불필요한 배열 복사를 없앨 수 있습니다. | 메모리 사용량 O(1) 로 감소 |
| **해시맵 활용** | `chars` 와 `limits` 를 `Map<Character, Integer>` 로 변환한 뒤, `word` 를 한 번만 순회하면서 해당 문자가 맵에 있으면 남은 카운트를 감소시키는 방식으로 구현하면 시간 복잡도를 **O(N + M)** 로 개선할 수 있습니다. | 두 중첩 루프 제거, 대규모 입력에서도 빠른 수행 |
| **제한값 0 조기 스킵** | `limits[i] == 0` 인 경우 바로 건너뛰면 불필요한 내부 루프를 피할 수 있습니다. | 약간의 성능 향상 |
| **입력 검증** | `limits.length != chars.length` 와 같은 비정상적인 입력에 대한 방어 코드를 추가하면 안정성이 높아집니다. | 런타임 오류 방지 |
| **변수명 명확화** | `max` 보다는 `remaining` 같은 이름이 의미를 더 잘 전달합니다. | 가독성 향상 |

**예시 개선 코드 (HashMap 사용)**  

```java
class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        if (chars.length() != limits.length) return 0; // 입력 검증

        Map<Character, Integer> allowed = new HashMap<>();
        for (int i = 0; i < chars.length(); i++) {
            if (limits[i] > 0) {
                allowed.put(chars.charAt(i), limits[i]);
            }
        }

        int score = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            Integer cnt = allowed.get(c);
            if (cnt != null && cnt > 0) {
                score++;
                allowed.put(c, cnt - 1);
            }
        }
        return score;
    }
}
```

- 이 구현은 `word` 를 한 번만 순회하므로 **O(N + M)** 시간, **O(K)** (K = 서로 다른 허용 문자 수) 공간을 사용합니다.  
- 전체적인 효율성과 가독성이 크게 향상됩니다.
