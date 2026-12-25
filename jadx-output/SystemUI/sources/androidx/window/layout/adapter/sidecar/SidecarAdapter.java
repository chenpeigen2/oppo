package androidx.window.layout.adapter.sidecar;

import android.annotation.SuppressLint;
import androidx.window.core.AndroidLogger;
import androidx.window.core.Bounds;
import androidx.window.core.SpecificationComputer;
import androidx.window.core.VerificationMode;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.sidecar.SidecarAdapter;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SidecarAdapter {
    public static final Companion Companion = new Companion(0);
    public static final String TAG = "SidecarAdapter";
    private final VerificationMode verificationMode;

    public /* synthetic */ SidecarAdapter(int i) {
        this(VerificationMode.QUIET);
    }

    public final boolean isEqualSidecarDeviceState(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (Intrinsics.areEqual(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        if (sidecarDeviceState == null || sidecarDeviceState2 == null) {
            return false;
        }
        Companion companion = Companion;
        return companion.getSidecarDevicePosture$window(sidecarDeviceState) == companion.getSidecarDevicePosture$window(sidecarDeviceState2);
    }

    public final boolean isEqualSidecarWindowLayoutInfo(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (Intrinsics.areEqual(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        Companion companion = Companion;
        List<SidecarDisplayFeature> sidecarDisplayFeatures = companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo);
        List<SidecarDisplayFeature> sidecarDisplayFeatures2 = companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo2);
        if (sidecarDisplayFeatures != sidecarDisplayFeatures2) {
            if (sidecarDisplayFeatures != null && sidecarDisplayFeatures2 != null && sidecarDisplayFeatures.size() == sidecarDisplayFeatures2.size()) {
                int size = sidecarDisplayFeatures.size();
                for (int i = 0; i < size; i++) {
                    SidecarDisplayFeature sidecarDisplayFeature = sidecarDisplayFeatures.get(i);
                    SidecarDisplayFeature sidecarDisplayFeature2 = sidecarDisplayFeatures2.get(i);
                    if (Intrinsics.areEqual(sidecarDisplayFeature, sidecarDisplayFeature2) ? true : (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) ? false : Intrinsics.areEqual(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect())) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final WindowLayoutInfo translate(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (sidecarWindowLayoutInfo == null) {
            return new WindowLayoutInfo(CollectionsKt__CollectionsKt.emptyList());
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        Companion companion = Companion;
        companion.setSidecarDevicePosture(sidecarDeviceState2, companion.getSidecarDevicePosture$window(sidecarDeviceState));
        return new WindowLayoutInfo(translate(companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final DisplayFeature translate$window(SidecarDisplayFeature sidecarDisplayFeature, SidecarDeviceState sidecarDeviceState) {
        HardwareFoldingFeature.Type fold;
        FoldingFeature.State state;
        SpecificationComputer specificationComputerStartSpecification = SpecificationComputer.Companion.startSpecification(sidecarDisplayFeature, TAG, this.verificationMode, AndroidLogger.INSTANCE);
        final int i = 0;
        SpecificationComputer specificationComputerRequire = specificationComputerStartSpecification.require("Type must be either TYPE_FOLD or TYPE_HINGE", new Function1() { // from class: androidx.window.layout.adapter.sidecar.SidecarAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = true;
                SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) obj;
                switch (i) {
                    case 0:
                        SidecarAdapter.Companion companion = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature2.getType() != 1 && sidecarDisplayFeature2.getType() != 2) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SidecarAdapter.Companion companion2 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature2.getRect().width() == 0 && sidecarDisplayFeature2.getRect().height() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SidecarAdapter.Companion companion3 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature2.getType() == 1 && sidecarDisplayFeature2.getRect().width() != 0 && sidecarDisplayFeature2.getRect().height() != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SidecarAdapter.Companion companion4 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature2.getRect().left != 0 && sidecarDisplayFeature2.getRect().top != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i2 = 1;
        final int i3 = 2;
        final int i4 = 3;
        SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) specificationComputerRequire.require("Feature bounds must not be 0", new Function1() { // from class: androidx.window.layout.adapter.sidecar.SidecarAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = true;
                SidecarDisplayFeature sidecarDisplayFeature22 = (SidecarDisplayFeature) obj;
                switch (i2) {
                    case 0:
                        SidecarAdapter.Companion companion = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() != 1 && sidecarDisplayFeature22.getType() != 2) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SidecarAdapter.Companion companion2 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().width() == 0 && sidecarDisplayFeature22.getRect().height() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SidecarAdapter.Companion companion3 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() == 1 && sidecarDisplayFeature22.getRect().width() != 0 && sidecarDisplayFeature22.getRect().height() != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SidecarAdapter.Companion companion4 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().left != 0 && sidecarDisplayFeature22.getRect().top != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }).require("TYPE_FOLD must have 0 area", new Function1() { // from class: androidx.window.layout.adapter.sidecar.SidecarAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = true;
                SidecarDisplayFeature sidecarDisplayFeature22 = (SidecarDisplayFeature) obj;
                switch (i3) {
                    case 0:
                        SidecarAdapter.Companion companion = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() != 1 && sidecarDisplayFeature22.getType() != 2) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SidecarAdapter.Companion companion2 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().width() == 0 && sidecarDisplayFeature22.getRect().height() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SidecarAdapter.Companion companion3 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() == 1 && sidecarDisplayFeature22.getRect().width() != 0 && sidecarDisplayFeature22.getRect().height() != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SidecarAdapter.Companion companion4 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().left != 0 && sidecarDisplayFeature22.getRect().top != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }).require("Feature be pinned to either left or top", new Function1() { // from class: androidx.window.layout.adapter.sidecar.SidecarAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z = true;
                SidecarDisplayFeature sidecarDisplayFeature22 = (SidecarDisplayFeature) obj;
                switch (i4) {
                    case 0:
                        SidecarAdapter.Companion companion = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() != 1 && sidecarDisplayFeature22.getType() != 2) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        SidecarAdapter.Companion companion2 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().width() == 0 && sidecarDisplayFeature22.getRect().height() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        SidecarAdapter.Companion companion3 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getType() == 1 && sidecarDisplayFeature22.getRect().width() != 0 && sidecarDisplayFeature22.getRect().height() != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        SidecarAdapter.Companion companion4 = SidecarAdapter.Companion;
                        if (sidecarDisplayFeature22.getRect().left != 0 && sidecarDisplayFeature22.getRect().top != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }).compute();
        if (sidecarDisplayFeature2 == null) {
            return null;
        }
        int type = sidecarDisplayFeature2.getType();
        if (type == 1) {
            fold = HardwareFoldingFeature.Type.Companion.getFOLD();
        } else {
            if (type != 2) {
                return null;
            }
            fold = HardwareFoldingFeature.Type.Companion.getHINGE();
        }
        int sidecarDevicePosture$window = Companion.getSidecarDevicePosture$window(sidecarDeviceState);
        if (sidecarDevicePosture$window == 0 || sidecarDevicePosture$window == 1) {
            return null;
        }
        if (sidecarDevicePosture$window == 2) {
            state = FoldingFeature.State.HALF_OPENED;
        } else {
            if (sidecarDevicePosture$window != 3 && sidecarDevicePosture$window == 4) {
                return null;
            }
            state = FoldingFeature.State.FLAT;
        }
        return new HardwareFoldingFeature(new Bounds(sidecarDisplayFeature.getRect()), fold, state);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final int getRawSidecarDevicePosture(SidecarDeviceState sidecarDeviceState) {
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                try {
                    Class[] clsArr = new Class[0];
                    return ((Integer) SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null)).intValue();
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    return 0;
                }
            }
        }

        public final int getSidecarDevicePosture$window(SidecarDeviceState sidecarDeviceState) {
            int rawSidecarDevicePosture = getRawSidecarDevicePosture(sidecarDeviceState);
            if (rawSidecarDevicePosture < 0 || rawSidecarDevicePosture > 4) {
                return 0;
            }
            return rawSidecarDevicePosture;
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final List<SidecarDisplayFeature> getSidecarDisplayFeatures(SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            try {
                try {
                    List<SidecarDisplayFeature> list = sidecarWindowLayoutInfo.displayFeatures;
                    return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            } catch (NoSuchFieldError unused2) {
                Class[] clsArr = new Class[0];
                return (List) SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final void setSidecarDevicePosture(SidecarDeviceState sidecarDeviceState, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                try {
                    sidecarDeviceState.posture = i;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } catch (NoSuchFieldError unused2) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i));
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final void setSidecarDisplayFeatures(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, List<SidecarDisplayFeature> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                try {
                    sidecarWindowLayoutInfo.displayFeatures = list;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } catch (NoSuchFieldError unused2) {
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, list);
            }
        }

        private Companion() {
        }
    }

    public SidecarAdapter() {
        this(0);
    }

    public SidecarAdapter(VerificationMode verificationMode) {
        this.verificationMode = verificationMode;
    }

    public final List<DisplayFeature> translate(List<SidecarDisplayFeature> list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            DisplayFeature displayFeatureTranslate$window = translate$window((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (displayFeatureTranslate$window != null) {
                arrayList.add(displayFeatureTranslate$window);
            }
        }
        return arrayList;
    }
}
