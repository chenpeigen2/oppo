package androidx.compose.material3.carousel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeylinesKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ Arrangement f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                Arrangement arrangement = this.f$1;
                float f2 = this.f$2;
                KeylineListScopeImpl keylineListScopeImpl = (KeylineListScopeImpl) obj;
                keylineListScopeImpl.add(f, true);
                int largeCount = arrangement.getLargeCount();
                for (int i = 0; i < largeCount; i++) {
                    keylineListScopeImpl.add(arrangement.getLargeSize(), false);
                }
                int mediumCount = arrangement.getMediumCount();
                for (int i2 = 0; i2 < mediumCount; i2++) {
                    keylineListScopeImpl.add(arrangement.getMediumSize(), false);
                }
                int smallCount = arrangement.getSmallCount();
                for (int i3 = 0; i3 < smallCount; i3++) {
                    keylineListScopeImpl.add(arrangement.getSmallSize(), false);
                }
                keylineListScopeImpl.add(f2, true);
                break;
            default:
                float f3 = this.f$0;
                Arrangement arrangement2 = this.f$1;
                float f4 = this.f$2;
                KeylineListScopeImpl keylineListScopeImpl2 = (KeylineListScopeImpl) obj;
                keylineListScopeImpl2.add(f3, true);
                int smallCount2 = arrangement2.getSmallCount() / 2;
                for (int i4 = 0; i4 < smallCount2; i4++) {
                    keylineListScopeImpl2.add(arrangement2.getSmallSize(), false);
                }
                int mediumCount2 = arrangement2.getMediumCount() / 2;
                for (int i5 = 0; i5 < mediumCount2; i5++) {
                    keylineListScopeImpl2.add(arrangement2.getMediumSize(), false);
                }
                int largeCount2 = arrangement2.getLargeCount();
                for (int i6 = 0; i6 < largeCount2; i6++) {
                    keylineListScopeImpl2.add(arrangement2.getLargeSize(), false);
                }
                int mediumCount3 = arrangement2.getMediumCount() / 2;
                for (int i7 = 0; i7 < mediumCount3; i7++) {
                    keylineListScopeImpl2.add(arrangement2.getMediumSize(), false);
                }
                int smallCount3 = arrangement2.getSmallCount() / 2;
                for (int i8 = 0; i8 < smallCount3; i8++) {
                    keylineListScopeImpl2.add(arrangement2.getSmallSize(), false);
                }
                keylineListScopeImpl2.add(f4, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
