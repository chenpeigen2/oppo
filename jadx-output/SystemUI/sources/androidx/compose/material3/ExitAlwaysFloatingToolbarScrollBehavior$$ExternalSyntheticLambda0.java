package androidx.compose.material3;

import androidx.compose.material3.FloatingToolbarExitDirection;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExitAlwaysFloatingToolbarScrollBehavior f$0;
    public /* synthetic */ Ref$BooleanRef f$1;

    public /* synthetic */ ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        float fIntBitsToFloat;
        float f2;
        float fIntBitsToFloat2;
        float f3;
        switch (this.$r8$classId) {
            case 0:
                ExitAlwaysFloatingToolbarScrollBehavior exitAlwaysFloatingToolbarScrollBehavior = this.f$0;
                Ref$BooleanRef ref$BooleanRef = this.f$1;
                float fFloatValue = ((Float) obj).floatValue();
                FloatingToolbarExitDirection.Companion companion = FloatingToolbarExitDirection.Companion;
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new FloatingToolbarExitDirection[]{FloatingToolbarExitDirection.m1309boximpl(companion.m1313getStart8LIK8E()), FloatingToolbarExitDirection.m1309boximpl(companion.m1312getEnd8LIK8E())}).contains(FloatingToolbarExitDirection.m1309boximpl(exitAlwaysFloatingToolbarScrollBehavior.mo1256getExitDirection8LIK8E())) && ref$BooleanRef.element) {
                    fFloatValue = -fFloatValue;
                }
                int iMo1256getExitDirection8LIK8E = exitAlwaysFloatingToolbarScrollBehavior.mo1256getExitDirection8LIK8E();
                if (iMo1256getExitDirection8LIK8E == companion.m1313getStart8LIK8E() || iMo1256getExitDirection8LIK8E == companion.m1314getTop8LIK8E()) {
                    FloatingToolbarStateImpl floatingToolbarStateImpl = (FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior.getState();
                    floatingToolbarStateImpl.setOffset(floatingToolbarStateImpl.getOffset() + fFloatValue);
                } else if (iMo1256getExitDirection8LIK8E == companion.m1312getEnd8LIK8E() || iMo1256getExitDirection8LIK8E == companion.m1311getBottom8LIK8E()) {
                    FloatingToolbarStateImpl floatingToolbarStateImpl2 = (FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior.getState();
                    floatingToolbarStateImpl2.setOffset(floatingToolbarStateImpl2.getOffset() - fFloatValue);
                }
                break;
            default:
                ExitAlwaysFloatingToolbarScrollBehavior exitAlwaysFloatingToolbarScrollBehavior2 = this.f$0;
                Ref$BooleanRef ref$BooleanRef2 = this.f$1;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                long jPositionInParent = LayoutCoordinatesKt.positionInParent(layoutCoordinates);
                LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
                long jMo3828getSizeYbymL2g = parentLayoutCoordinates != null ? parentLayoutCoordinates.mo3828getSizeYbymL2g() : IntSize.Companion.m4577getZeroYbymL2g();
                int iMo3828getSizeYbymL2g = (int) (layoutCoordinates.mo3828getSizeYbymL2g() >> 32);
                int iMo3828getSizeYbymL2g2 = (int) (layoutCoordinates.mo3828getSizeYbymL2g() & 4294967295L);
                int iMo1256getExitDirection8LIK8E2 = exitAlwaysFloatingToolbarScrollBehavior2.mo1256getExitDirection8LIK8E();
                FloatingToolbarExitDirection.Companion companion2 = FloatingToolbarExitDirection.Companion;
                if (iMo1256getExitDirection8LIK8E2 == companion2.m1313getStart8LIK8E()) {
                    if (ref$BooleanRef2.element) {
                        f = (int) (jMo3828getSizeYbymL2g >> 32);
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jPositionInParent >> 32));
                        f3 = f - fIntBitsToFloat;
                    } else {
                        f2 = iMo3828getSizeYbymL2g;
                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (jPositionInParent >> 32));
                        f3 = f2 + fIntBitsToFloat2;
                    }
                } else if (iMo1256getExitDirection8LIK8E2 == companion2.m1312getEnd8LIK8E()) {
                    if (ref$BooleanRef2.element) {
                        f2 = iMo3828getSizeYbymL2g;
                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (jPositionInParent >> 32));
                        f3 = f2 + fIntBitsToFloat2;
                    } else {
                        f = (int) (jMo3828getSizeYbymL2g >> 32);
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jPositionInParent >> 32));
                        f3 = f - fIntBitsToFloat;
                    }
                } else if (iMo1256getExitDirection8LIK8E2 == companion2.m1314getTop8LIK8E()) {
                    f2 = iMo3828getSizeYbymL2g2;
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (jPositionInParent & 4294967295L));
                    f3 = f2 + fIntBitsToFloat2;
                } else {
                    f = (int) (jMo3828getSizeYbymL2g & 4294967295L);
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jPositionInParent & 4294967295L));
                    f3 = f - fIntBitsToFloat;
                }
                ((FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior2.getState()).setOffsetLimit(-(f3 - ((FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior2.getState()).getOffset()));
                break;
        }
        return Unit.INSTANCE;
    }
}
