package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.util.Either;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String name;
        boolean inflateSignalStrength;
        int numberOfLevels;
        String str = "Carrier Merged Network";
        int level = 0;
        int level2 = 0;
        z = false;
        boolean z = false;
        int activity = 0;
        switch (this.$r8$classId) {
            case 0:
                Either either = (Either) obj2;
                if (!(either instanceof Either.First)) {
                    if (!(either instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        level = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either).value).getLevel();
                    }
                } else {
                    Integer level3 = ((FakeNetworkEventModel.Mobile) ((Either.First) either).value).getLevel();
                    if (level3 != null) {
                        level = level3.intValue();
                    }
                }
                break;
            case 1:
                Either either2 = (Either) obj2;
                if (!(either2 instanceof Either.First)) {
                    if (!(either2 instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        activity = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either2).value).getActivity();
                    }
                } else {
                    Integer activity2 = ((FakeNetworkEventModel.Mobile) ((Either.First) either2).value).getActivity();
                    if (activity2 != null) {
                        activity = activity2.intValue();
                    }
                }
                break;
            case 2:
                Either either3 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile = (FakeNetworkEventModel.Mobile) (either3 instanceof Either.First ? ((Either.First) either3).value : null);
                break;
            case 3:
                Either either4 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile2 = (FakeNetworkEventModel.Mobile) (either4 instanceof Either.First ? ((Either.First) either4).value : null);
                break;
            case 4:
                Either either5 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile3 = (FakeNetworkEventModel.Mobile) (either5 instanceof Either.First ? ((Either.First) either5).value : null);
                if (mobile3 != null && (name = mobile3.getName()) != null) {
                    str = name;
                }
                break;
            case 5:
                Either either6 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile4 = (FakeNetworkEventModel.Mobile) (either6 instanceof Either.First ? ((Either.First) either6).value : null);
                if (mobile4 != null) {
                    str = mobile4.getName() + " " + mobile4.getSubId();
                }
                break;
            case 6:
                break;
            case 7:
                Either either7 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile5 = (FakeNetworkEventModel.Mobile) (either7 instanceof Either.First ? ((Either.First) either7).value : null);
                break;
            case 8:
                Either either8 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile6 = (FakeNetworkEventModel.Mobile) (either8 instanceof Either.First ? ((Either.First) either8).value : null);
                break;
            case 9:
                Either either9 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile7 = (FakeNetworkEventModel.Mobile) (either9 instanceof Either.First ? ((Either.First) either9).value : null);
                break;
            case 10:
                Either either10 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile8 = (FakeNetworkEventModel.Mobile) (either10 instanceof Either.First ? ((Either.First) either10).value : null);
                if (mobile8 != null) {
                    break;
                }
                break;
            case 11:
                Either either11 = (Either) obj2;
                if (!(either11 instanceof Either.First)) {
                    if (!(either11 instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    }
                } else {
                    Integer level4 = ((FakeNetworkEventModel.Mobile) ((Either.First) either11).value).getLevel();
                    if (level4 != null && level4.intValue() > 0) {
                    }
                    break;
                }
                z = true;
                break;
            case 12:
                break;
            case 13:
                Either either12 = (Either) obj2;
                if (!(either12 instanceof Either.First)) {
                    if (!(either12 instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        inflateSignalStrength = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either12).value).getInflateSignalStrength();
                    }
                } else {
                    inflateSignalStrength = ((FakeNetworkEventModel.Mobile) ((Either.First) either12).value).getInflateStrength();
                }
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                Object objM5870constructorimpl = Either.Second.m5870constructorimpl((FakeWifiEventModel.CarrierMerged) obj2);
                Either.Second second = new Either.Second();
                second.value = objM5870constructorimpl;
                VarHandle.storeStoreFence();
                break;
            case 17:
                Either either13 = (Either) obj2;
                if (!(either13 instanceof Either.First)) {
                    if (!(either13 instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        numberOfLevels = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either13).value).getNumberOfLevels();
                    }
                } else {
                    numberOfLevels = MobileConnectionRepository.Companion.getDEFAULT_NUM_LEVELS();
                }
                break;
            default:
                Either either14 = (Either) obj2;
                if (!(either14 instanceof Either.First)) {
                    if (!(either14 instanceof Either.Second)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        break;
                    } else {
                        level2 = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either14).value).getLevel();
                    }
                } else {
                    Integer level5 = ((FakeNetworkEventModel.Mobile) ((Either.First) either14).value).getLevel();
                    if (level5 != null) {
                        level2 = level5.intValue();
                    }
                }
                break;
        }
        return null;
    }
}
