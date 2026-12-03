package factory;

import enums.SplitType;
import strategy.EqualSplit;
import strategy.ExactSplit;
import strategy.PercentSplit;
import strategy.SplitStrategy;

import java.util.Map;

// Factory: the only place that knows which strategy class belongs to which split type
public class SplitStrategyFactory {
    // Strategies hold no data, so one shared object per type is created once and reused
    private static final Map<SplitType, SplitStrategy> strategies = Map.of(
            SplitType.EQUAL, new EqualSplit(),
            SplitType.EXACT, new ExactSplit(),
            SplitType.PERCENTAGE, new PercentSplit()
    );

    public static SplitStrategy getStrategy(SplitType splitType) {
        return strategies.get(splitType);
    }
}
