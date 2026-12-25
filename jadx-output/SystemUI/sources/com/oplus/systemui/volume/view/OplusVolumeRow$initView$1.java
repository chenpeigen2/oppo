package com.oplus.systemui.volume.view;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeRow$initView$1 implements EffectiveAnimationListener {
    public static final OplusVolumeRow$initView$1 INSTANCE = new OplusVolumeRow$initView$1();

    @Override // com.oplus.anim.EffectiveAnimationListener
    public final void onResult(Object obj) {
        LogUtil.e$default(LogUtil.TAG_VOLUME, OplusVolumeRow.TAG, FileProvider$$ExternalSyntheticOutline0.m("EffectiveAnimationView setAnimation failed: ", ((Throwable) obj).getMessage()), null, 8);
    }
}
