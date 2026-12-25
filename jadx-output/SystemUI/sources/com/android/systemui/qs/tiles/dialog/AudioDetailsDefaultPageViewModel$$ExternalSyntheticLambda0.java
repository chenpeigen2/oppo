package com.android.systemui.qs.tiles.dialog;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AudioDetailsDefaultPageViewModel f$0;

    public /* synthetic */ AudioDetailsDefaultPageViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AudioDetailsDefaultPageViewModel audioDetailsDefaultPageViewModel = this.f$0;
        switch (i) {
            case 0:
                return audioDetailsDefaultPageViewModel.getVolumePanelViewModel();
            case 1:
                return AudioDetailsDefaultPageViewModel.m6526$r8$lambda$7nntEA7nzWuxQ_P9bWxbddFzQ8(audioDetailsDefaultPageViewModel);
            default:
                return AudioDetailsDefaultPageViewModel.$r8$lambda$os38v51WgYNUmZb1wwF7jLNOaaU(audioDetailsDefaultPageViewModel);
        }
    }
}
