package com.android.systemui.plugins.qs;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SepTileSpecRepository {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int POSITION_AT_END = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int POSITION_AT_END = -1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static Object operateTiles(SepTileSpecRepository sepTileSpecRepository, int i, List<? extends TileSpecOperate> list, Continuation continuation) {
            Object objOperateTiles = SepTileSpecRepository.super.operateTiles(i, list, continuation);
            return objOperateTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOperateTiles : Unit.INSTANCE;
        }

        @Deprecated
        public static Object removeUser(SepTileSpecRepository sepTileSpecRepository, int i, Continuation continuation) {
            Object objRemoveUser = SepTileSpecRepository.super.removeUser(i, continuation);
            return objRemoveUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveUser : Unit.INSTANCE;
        }

        @Deprecated
        public static void setSuperPowerState(SepTileSpecRepository sepTileSpecRepository, boolean z) {
            SepTileSpecRepository.super.setSuperPowerState(z);
        }

        @Deprecated
        public static void setWillBeingState(SepTileSpecRepository sepTileSpecRepository, boolean z) {
            SepTileSpecRepository.super.setWillBeingState(z);
        }
    }

    static /* synthetic */ Object addTile$default(SepTileSpecRepository sepTileSpecRepository, int i, String str, int i2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: addTile");
            return null;
        }
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return sepTileSpecRepository.addTile(i, str, i2, continuation);
    }

    static /* synthetic */ Object operateTiles$suspendImpl(SepTileSpecRepository sepTileSpecRepository, int i, List<? extends TileSpecOperate> list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object reconcileRestore$default(SepTileSpecRepository sepTileSpecRepository, int i, String str, boolean z, Set set, Set set2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: reconcileRestore");
            return null;
        }
        if ((i2 & 16) != 0) {
            set2 = SetsKt__SetsKt.emptySet();
        }
        return sepTileSpecRepository.reconcileRestore(i, str, z, set, set2, continuation);
    }

    static /* synthetic */ Object removeUser$suspendImpl(SepTileSpecRepository sepTileSpecRepository, int i, Continuation continuation) {
        return Unit.INSTANCE;
    }

    Object addTile(int i, String str, int i2, Continuation continuation);

    default Object operateTiles(int i, List<? extends TileSpecOperate> list, Continuation continuation) {
        return operateTiles$suspendImpl(this, i, list, continuation);
    }

    Object reconcileRestore(int i, String str, boolean z, Set<String> set, Set<String> set2, Continuation continuation);

    Object removeTiles(int i, Collection<String> collection, Continuation continuation);

    default Object removeUser(int i, Continuation continuation) {
        return removeUser$suspendImpl(this, i, continuation);
    }

    default void setSuperPowerState(boolean z) {
    }

    Object setTiles(int i, List<String> list, Continuation continuation);

    default void setWillBeingState(boolean z) {
    }

    Object tilesSpecs(int i, Continuation continuation);
}
