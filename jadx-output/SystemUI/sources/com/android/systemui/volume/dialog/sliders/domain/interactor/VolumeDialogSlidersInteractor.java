package com.android.systemui.volume.dialog.sliders.domain.interactor;

import android.content.pm.PackageManager;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import java.lang.invoke.VarHandle;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSlidersInteractor {
    private final CoroutineScope coroutineScope;
    private final PackageManager packageManager;
    private final Flow sliders;
    private final StreamsSorter streamsSorter = new StreamsSorter();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StreamsSorter implements Comparator {
        private final List<Function1> priorityPredicates;

        public StreamsSorter() {
            final int i = 0;
            final int i2 = 1;
            final int i3 = 2;
            final int i4 = 3;
            final int i5 = 4;
            final int i6 = 5;
            final int i7 = 6;
            final int i8 = 7;
            this.priorityPredicates = CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i2) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i3) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i4) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i5) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i6) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i7) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean z;
                    VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                    switch (i8) {
                        case 0:
                            z = volumeDialogStreamModel.isActive;
                            break;
                        case 1:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 3);
                        case 2:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 10);
                        case 3:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 2);
                        case 4:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 5);
                        case 5:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 0);
                        case 6:
                            return Boolean.valueOf(volumeDialogStreamModel.getStream() == 1);
                        default:
                            z = volumeDialogStreamModel.isDynamic;
                            break;
                    }
                    return Boolean.valueOf(z);
                }
            }});
        }

        @Override // java.util.Comparator
        public int compare(VolumeDialogStreamModel volumeDialogStreamModel, VolumeDialogStreamModel volumeDialogStreamModel2) {
            return getPriority(volumeDialogStreamModel) - getPriority(volumeDialogStreamModel2);
        }

        public final int getPriority(VolumeDialogStreamModel volumeDialogStreamModel) {
            Iterator<Function1> it = this.priorityPredicates.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((Boolean) it.next().invoke(volumeDialogStreamModel)).booleanValue()) {
                    break;
                }
                i++;
            }
            return i >= 0 ? i : volumeDialogStreamModel.getStream();
        }
    }

    public VolumeDialogSlidersInteractor(VolumeDialogStateInteractor volumeDialogStateInteractor, PackageManager packageManager, CoroutineScope coroutineScope) {
        this.packageManager = packageManager;
        this.coroutineScope = coroutineScope;
        Flow volumeDialogState = volumeDialogStateInteractor.getVolumeDialogState();
        VolumeDialogSlidersInteractor$special$$inlined$map$2 volumeDialogSlidersInteractor$special$$inlined$map$2 = new VolumeDialogSlidersInteractor$special$$inlined$map$2(1);
        volumeDialogSlidersInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = volumeDialogState;
        VarHandle.storeStoreFence();
        VolumeDialogSlidersInteractor$special$$inlined$map$1 volumeDialogSlidersInteractor$special$$inlined$map$1 = new VolumeDialogSlidersInteractor$special$$inlined$map$1();
        volumeDialogSlidersInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = volumeDialogSlidersInteractor$special$$inlined$map$2;
        volumeDialogSlidersInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowRunningReduce = FlowKt.runningReduce(volumeDialogSlidersInteractor$special$$inlined$map$1, new VolumeDialogSlidersInteractor$sliders$3(3, null));
        VolumeDialogSlidersInteractor$special$$inlined$map$2 volumeDialogSlidersInteractor$special$$inlined$map$22 = new VolumeDialogSlidersInteractor$special$$inlined$map$2(0);
        volumeDialogSlidersInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowRunningReduce;
        VarHandle.storeStoreFence();
        this.sliders = FlowKt.filterNotNull(FlowKt.stateIn(volumeDialogSlidersInteractor$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.getEagerly(), null));
    }

    public static final boolean access$shouldShowSliders(VolumeDialogSlidersInteractor volumeDialogSlidersInteractor, VolumeDialogStateModel volumeDialogStateModel, VolumeDialogStreamModel volumeDialogStreamModel) {
        if (volumeDialogStreamModel.isActive) {
            return true;
        }
        if (volumeDialogSlidersInteractor.packageManager.hasSystemFeature("android.software.leanback")) {
            return false;
        }
        return volumeDialogStreamModel.getStream() == 10 ? volumeDialogStateModel.getShouldShowA11ySlider() : volumeDialogStreamModel.getStream() == 99 || volumeDialogStreamModel.getStream() == 3 || volumeDialogStreamModel.isDynamic;
    }

    public final Flow getSliders() {
        return this.sliders;
    }
}
