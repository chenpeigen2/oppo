package com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPictorialBottomViewHelper implements PictorialBottomViewHelper {
    public boolean mIsVerticalLayout;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final PictorialMessageView createPictorialMessageView(Context context) {
        this.mIsVerticalLayout = context.getResources().getBoolean(R.bool.config_pictorial_message_is_vertical_layout);
        return (PictorialMessageView) LayoutInflater.from(context).inflate(this.mIsVerticalLayout ? R.layout.oplus_kgd_pictorial_vertical_message_view : R.layout.kgd_pictorial_horizontal_message_view, (ViewGroup) null);
    }
}
