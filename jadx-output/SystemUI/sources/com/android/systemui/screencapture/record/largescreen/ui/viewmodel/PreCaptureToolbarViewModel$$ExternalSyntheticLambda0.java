package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.net.Uri;
import android.os.Environment;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureToolbarViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureToolbarViewModel f$0;

    public /* synthetic */ PreCaptureToolbarViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String lastPathSegment;
        List listSplit$default;
        String str;
        List listSplit$default2;
        String customSaveLocationDisplayName;
        int i = this.$r8$classId;
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        switch (i) {
            case 0:
                KProperty[] kPropertyArr = PreCaptureToolbarViewModel.$$delegatedProperties;
                if (preCaptureToolbarViewModel.getCustomSaveLocationUriString().length() == 0 || (lastPathSegment = Uri.parse(preCaptureToolbarViewModel.getCustomSaveLocationUriString()).getLastPathSegment()) == null || (listSplit$default = StringsKt__StringsKt.split$default(lastPathSegment, new String[]{UserA11yQsShortcutsRepository.SETTING_SEPARATOR}, 0, 6)) == null || (str = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null || (listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"/"}, 0, 6)) == null) {
                    return null;
                }
                return (String) CollectionsKt___CollectionsKt.last(listSplit$default2);
            case 1:
                KProperty[] kPropertyArr2 = PreCaptureToolbarViewModel.$$delegatedProperties;
                return (preCaptureToolbarViewModel.isCustomSaveLocationActive() && (customSaveLocationDisplayName = preCaptureToolbarViewModel.getCustomSaveLocationDisplayName()) != null) ? customSaveLocationDisplayName : Environment.DIRECTORY_SCREENSHOTS;
            default:
                KProperty[] kPropertyArr3 = PreCaptureToolbarViewModel.$$delegatedProperties;
                if (!preCaptureToolbarViewModel.isCustomSaveLocationActive() || preCaptureToolbarViewModel.getCustomSaveLocationUriString().length() <= 0) {
                    return null;
                }
                return Uri.parse(preCaptureToolbarViewModel.getCustomSaveLocationUriString());
        }
    }
}
