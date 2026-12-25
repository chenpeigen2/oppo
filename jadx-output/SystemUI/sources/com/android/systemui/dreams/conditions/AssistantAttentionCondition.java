package com.android.systemui.dreams.conditions;

import com.android.systemui.assist.AssistManager;
import com.android.systemui.shared.condition.Condition;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AssistantAttentionCondition extends Condition {
    private final AssistManager assistManager;
    private final AssistManager.VisualQueryAttentionListener visualQueryAttentionListener;

    public AssistantAttentionCondition(CoroutineScope coroutineScope, AssistManager assistManager) {
        super(coroutineScope, (Boolean) null, 6);
        this.assistManager = assistManager;
        AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = new AssistantAttentionCondition$visualQueryAttentionListener$1();
        assistantAttentionCondition$visualQueryAttentionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.visualQueryAttentionListener = assistantAttentionCondition$visualQueryAttentionListener$1;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public int getStartStrategy() {
        return 0;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public Object start(Continuation continuation) {
        AssistManager assistManager = this.assistManager;
        AssistManager.VisualQueryAttentionListener visualQueryAttentionListener = this.visualQueryAttentionListener;
        if (!assistManager.mVisualQueryAttentionListeners.contains(visualQueryAttentionListener)) {
            assistManager.mVisualQueryAttentionListeners.add(visualQueryAttentionListener);
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
        AssistManager assistManager = this.assistManager;
        assistManager.mVisualQueryAttentionListeners.remove(this.visualQueryAttentionListener);
    }
}
