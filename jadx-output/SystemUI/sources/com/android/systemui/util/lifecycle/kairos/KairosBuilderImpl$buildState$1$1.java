package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalLoop;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateLoop;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class KairosBuilderImpl$buildState$1$1 implements KairosActivatable {
    public /* synthetic */ Function1 $block;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_apply;

    public /* synthetic */ KairosBuilderImpl$buildState$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        switch (this.$r8$classId) {
            case 0:
                ((StateLoop) this.$this_apply).setLoopback((State) this.$block.invoke(buildScope));
                break;
            case 1:
                ((EventsLoop) this.$this_apply).setLoopback((Events) this.$block.invoke(buildScope));
                break;
            default:
                ((IncrementalLoop) this.$this_apply).setLoopback((Incremental) this.$block.invoke(buildScope));
                break;
        }
    }
}
