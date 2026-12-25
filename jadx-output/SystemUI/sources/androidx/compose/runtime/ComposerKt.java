package androidx.compose.runtime;

import android.os.Trace;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.GapAnchorKt;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.tooling.ComposeStackTraceMode;
import com.android.systemui.compose.CompositionSlicesTracing$enable$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ComposerKt {
    private static CompositionTracer compositionTracer;
    public static int composeStackTraceMode = ComposeStackTraceMode.Companion.m2712getNoneMD5MrJc();
    private static final Object invocation = new OpaqueKey("provider");
    private static final Object provider = new OpaqueKey("provider");
    private static final Object compositionLocalMap = new OpaqueKey("compositionLocalMap");
    private static final Object providerValues = new OpaqueKey("providerValues");
    private static final Object providerMaps = new OpaqueKey("providers");
    private static final Object reference = new OpaqueKey("reference");

    public static final <T> T cache(Composer composer, boolean z, Function0 function0) {
        T t = (T) composer.rememberedValue();
        if (!z && t != Composer.Companion.getEmpty()) {
            return t;
        }
        T t2 = (T) function0.invoke();
        composer.updateRememberedValue(t2);
        return t2;
    }

    public static final void composeImmediateRuntimeError(String str) {
        throw new ComposeRuntimeError(Bundler$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void composeRuntimeError(String str) {
        throw new ComposeRuntimeError(Bundler$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void debugRuntimeCheck(boolean z, Function0 function0) {
    }

    public static final MovableContentState extractMovableContentAtCurrent(ControlledComposition controlledComposition, MovableContentStateReference movableContentStateReference, SlotWriter slotWriter, Applier applier) {
        MovableContentStateReference movableContentStateReference2;
        SlotTable slotTable;
        List listEmptyList;
        GapAnchor gapAnchor;
        long[] jArr;
        GapAnchor gapAnchor2;
        SlotTable slotTable2;
        int i;
        long[] jArr2;
        long j;
        int i2;
        boolean zIsEmpty;
        Object obj;
        int i3;
        SlotTable slotTable3;
        long j2;
        Object obj2;
        SlotTable slotTable4 = new SlotTable();
        if (slotWriter.getCollectingSourceInformation()) {
            slotTable4.collectSourceInformation();
        }
        if (slotWriter.getCollectingCalledInformation()) {
            slotTable4.collectCalledByInformation();
        }
        int currentGroup = slotWriter.getCurrentGroup();
        if (applier != null && slotWriter.nodeCount(currentGroup) > 0) {
            int parent = slotWriter.getParent();
            while (parent > 0 && !slotWriter.isNode(parent)) {
                parent = slotWriter.parent(parent);
            }
            if (parent >= 0 && slotWriter.isNode(parent)) {
                Object objNode = slotWriter.node(parent);
                int i4 = parent + 1;
                int iGroupSize = slotWriter.groupSize(parent) + parent;
                int iNodeCount = 0;
                while (i4 < iGroupSize) {
                    int iGroupSize2 = slotWriter.groupSize(i4) + i4;
                    if (iGroupSize2 > currentGroup) {
                        break;
                    }
                    iNodeCount += slotWriter.isNode(i4) ? 1 : slotWriter.nodeCount(i4);
                    i4 = iGroupSize2;
                }
                int iNodeCount2 = slotWriter.isNode(currentGroup) ? 1 : slotWriter.nodeCount(currentGroup);
                applier.down(objNode);
                applier.remove(iNodeCount, iNodeCount2);
                applier.up();
            }
        }
        GapAnchor gapAnchor3 = (GapAnchor) movableContentStateReference.getAnchor$runtime();
        if (gapAnchor3.getValid()) {
            CompositionImpl compositionImpl = (CompositionImpl) controlledComposition;
            if (compositionImpl.invalidations.getSize() > 0) {
                listEmptyList = new ArrayList();
                MutableScatterMap mutableScatterMap = compositionImpl.invalidations;
                long[] jArr3 = mutableScatterMap.metadata;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j3 = jArr3[i5];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j3 & 255) < 128) {
                                    int i9 = (i5 << 3) + i8;
                                    int i10 = i6;
                                    Object obj3 = mutableScatterMap.keys[i9];
                                    gapAnchor2 = gapAnchor3;
                                    Object obj4 = mutableScatterMap.values[i9];
                                    i = i8;
                                    if (obj4 instanceof MutableScatterSet) {
                                        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj4;
                                        Object[] objArr = mutableScatterSet.elements;
                                        long[] jArr4 = mutableScatterSet.metadata;
                                        jArr2 = jArr3;
                                        int length2 = jArr4.length - 2;
                                        if (length2 >= 0) {
                                            j = j3;
                                            int i11 = 0;
                                            while (true) {
                                                long j4 = jArr4[i11];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                    int i13 = 0;
                                                    while (i13 < i12) {
                                                        if ((j4 & 255) < 128) {
                                                            i3 = i13;
                                                            int i14 = (i11 << 3) + i3;
                                                            j2 = j4;
                                                            Object obj5 = objArr[i14];
                                                            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj3;
                                                            Anchor anchor = recomposeScopeImpl.getAnchor();
                                                            if (anchor != null) {
                                                                obj2 = obj3;
                                                                slotTable3 = slotTable4;
                                                                if (slotWriter.inGroup(GapAnchorKt.asGapAnchor(gapAnchor2), GapAnchorKt.asGapAnchor(anchor))) {
                                                                    listEmptyList.add(TuplesKt.to(recomposeScopeImpl, obj5));
                                                                    mutableScatterSet.removeElementAt(i14);
                                                                }
                                                                j4 = j2 >> i10;
                                                                i13 = i3 + 1;
                                                                obj3 = obj2;
                                                                slotTable4 = slotTable3;
                                                            } else {
                                                                slotTable3 = slotTable4;
                                                            }
                                                        } else {
                                                            i3 = i13;
                                                            slotTable3 = slotTable4;
                                                            j2 = j4;
                                                        }
                                                        obj2 = obj3;
                                                        j4 = j2 >> i10;
                                                        i13 = i3 + 1;
                                                        obj3 = obj2;
                                                        slotTable4 = slotTable3;
                                                    }
                                                    slotTable2 = slotTable4;
                                                    obj = obj3;
                                                    if (i12 != i10) {
                                                        break;
                                                    }
                                                } else {
                                                    slotTable2 = slotTable4;
                                                    obj = obj3;
                                                }
                                                if (i11 == length2) {
                                                    break;
                                                }
                                                i11++;
                                                obj3 = obj;
                                                slotTable4 = slotTable2;
                                                i10 = 8;
                                            }
                                        } else {
                                            slotTable2 = slotTable4;
                                            j = j3;
                                        }
                                        zIsEmpty = mutableScatterSet.isEmpty();
                                    } else {
                                        slotTable2 = slotTable4;
                                        jArr2 = jArr3;
                                        j = j3;
                                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) obj3;
                                        Anchor anchor2 = recomposeScopeImpl2.getAnchor();
                                        if (anchor2 == null || !slotWriter.inGroup(GapAnchorKt.asGapAnchor(gapAnchor2), GapAnchorKt.asGapAnchor(anchor2))) {
                                            zIsEmpty = false;
                                        } else {
                                            listEmptyList.add(TuplesKt.to(recomposeScopeImpl2, obj4));
                                            zIsEmpty = true;
                                        }
                                    }
                                    if (zIsEmpty) {
                                        mutableScatterMap.removeValueAt(i9);
                                    }
                                    i2 = 8;
                                } else {
                                    gapAnchor2 = gapAnchor3;
                                    slotTable2 = slotTable4;
                                    i = i8;
                                    jArr2 = jArr3;
                                    j = j3;
                                    i2 = i6;
                                }
                                j3 = j >> i2;
                                i8 = i + 1;
                                i6 = i2;
                                gapAnchor3 = gapAnchor2;
                                jArr3 = jArr2;
                                slotTable4 = slotTable2;
                            }
                            gapAnchor = gapAnchor3;
                            slotTable = slotTable4;
                            jArr = jArr3;
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            gapAnchor = gapAnchor3;
                            slotTable = slotTable4;
                            jArr = jArr3;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        gapAnchor3 = gapAnchor;
                        jArr3 = jArr;
                        slotTable4 = slotTable;
                    }
                } else {
                    slotTable = slotTable4;
                }
            } else {
                slotTable = slotTable4;
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            movableContentStateReference2 = movableContentStateReference;
            movableContentStateReference2.setInvalidations$runtime(CollectionsKt___CollectionsKt.plus((Collection) movableContentStateReference.getInvalidations$runtime(), (Iterable) listEmptyList));
        } else {
            movableContentStateReference2 = movableContentStateReference;
            slotTable = slotTable4;
        }
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        try {
            slotWriterOpenWriter.beginInsert();
            slotWriterOpenWriter.startGroup(126665345, movableContentStateReference2.getContent$runtime());
            SlotWriter.markGroup$default(slotWriterOpenWriter);
            slotWriterOpenWriter.update(movableContentStateReference2.getParameter$runtime());
            List<GapAnchor> listMoveTo = slotWriter.moveTo(GapAnchorKt.asGapAnchor(movableContentStateReference2.getAnchor$runtime()), 1, slotWriterOpenWriter);
            slotWriterOpenWriter.skipGroup();
            slotWriterOpenWriter.endGroup();
            slotWriterOpenWriter.endInsert();
            slotWriterOpenWriter.close(true);
            SlotTable slotTable5 = slotTable;
            MovableContentState movableContentState = new MovableContentState(slotTable5);
            RecomposeScopeImpl.Companion companion = RecomposeScopeImpl.Companion;
            if (!companion.hasAnchoredRecomposeScopes$runtime(slotTable5, listMoveTo)) {
                return movableContentState;
            }
            ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 = new ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1();
            composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1.$composition = controlledComposition;
            composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1.$reference = movableContentStateReference2;
            VarHandle.storeStoreFence();
            slotWriterOpenWriter = slotTable5.openWriter();
            try {
                companion.adoptAnchoredScopes$runtime(slotWriterOpenWriter, listMoveTo, composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1);
                slotWriterOpenWriter.close(true);
                return movableContentState;
            } finally {
            }
        } finally {
        }
    }

    public static final int getComposeStackTraceMode() {
        return composeStackTraceMode;
    }

    public static final Object getCompositionLocalMap() {
        return compositionLocalMap;
    }

    public static /* synthetic */ void getCompositionLocalMap$annotations() {
    }

    public static /* synthetic */ void getCompositionLocalMapKey$annotations() {
    }

    private static /* synthetic */ void getCompositionTracer$annotations() {
    }

    public static final Object getInvocation() {
        return invocation;
    }

    public static /* synthetic */ void getInvocation$annotations() {
    }

    public static /* synthetic */ void getInvocationKey$annotations() {
    }

    public static final Object getProvider() {
        return provider;
    }

    public static /* synthetic */ void getProvider$annotations() {
    }

    public static /* synthetic */ void getProviderKey$annotations() {
    }

    public static final Object getProviderMaps() {
        return providerMaps;
    }

    public static /* synthetic */ void getProviderMaps$annotations() {
    }

    public static /* synthetic */ void getProviderMapsKey$annotations() {
    }

    public static final Object getProviderValues() {
        return providerValues;
    }

    public static /* synthetic */ void getProviderValues$annotations() {
    }

    public static /* synthetic */ void getProviderValuesKey$annotations() {
    }

    public static final Object getReference() {
        return reference;
    }

    public static /* synthetic */ void getReference$annotations() {
    }

    public static /* synthetic */ void getReferenceKey$annotations() {
    }

    public static /* synthetic */ void getReuseKey$annotations() {
    }

    public static final boolean isAfterFirstChild(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() > slotWriter.getParent() + 1;
    }

    public static final boolean isTraceInProgress() {
        return compositionTracer != null && Trace.isEnabled();
    }

    public static final void removeCurrentGroup(SlotWriter slotWriter, RememberManager rememberManager) {
        int currentGroup = slotWriter.getCurrentGroup();
        ComposerKt$$ExternalSyntheticLambda0 composerKt$$ExternalSyntheticLambda0 = new ComposerKt$$ExternalSyntheticLambda0();
        composerKt$$ExternalSyntheticLambda0.f$0 = rememberManager;
        VarHandle.storeStoreFence();
        slotWriter.forAllDataInRememberOrder(currentGroup, composerKt$$ExternalSyntheticLambda0);
        slotWriter.removeGroup();
    }

    public static final void runtimeCheck(boolean z, Function0 function0) {
        if (z) {
            return;
        }
        composeImmediateRuntimeError((String) function0.invoke());
    }

    /* renamed from: setComposeStackTraceMode-76WK1J0, reason: not valid java name */
    public static final void m2584setComposeStackTraceMode76WK1J0(int i) {
        composeStackTraceMode = i;
    }

    public static final void sourceInformation(Composer composer, String str) {
        composer.sourceInformation(str);
    }

    public static final void sourceInformationMarkerEnd(Composer composer) {
        composer.sourceInformationMarkerEnd();
    }

    public static final void sourceInformationMarkerStart(Composer composer, int i, String str) {
        composer.sourceInformationMarkerStart(i, str);
    }

    public static final void traceEventEnd() {
        if (compositionTracer != null) {
            Trace.traceEnd(4096L);
        }
    }

    public static final void traceEventStart(int i, int i2, int i3, String str) {
        CompositionTracer compositionTracer2 = compositionTracer;
        if (compositionTracer2 != null) {
            ((CompositionSlicesTracing$enable$1) compositionTracer2).traceEventStart(i, i2, i3, str);
        }
    }

    public static final <R> void withAfterAnchorInfo(SlotWriter slotWriter, Anchor anchor, Function2 function2) {
        int iAnchorIndex;
        int slotsSize;
        if (anchor == null || !((GapAnchor) anchor).getValid()) {
            iAnchorIndex = -1;
            slotsSize = -1;
        } else {
            iAnchorIndex = slotWriter.anchorIndex(GapAnchorKt.asGapAnchor(anchor));
            slotsSize = slotWriter.getSlotsSize() - slotWriter.slotsEndAllIndex$runtime(iAnchorIndex);
        }
        function2.invoke(Integer.valueOf(iAnchorIndex), Integer.valueOf(slotsSize));
    }

    public static final boolean isAfterFirstChild(SlotReader slotReader) {
        return slotReader.getCurrentGroup() > slotReader.getParent() + 1;
    }
}
