package com.oplusos.systemui.common.inline;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import com.oplus.sysuiinlineview.host.view.SysUiInlineSurfaceView;
import com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemUIInlineViewHelper$defaultViewFactory$1 implements SysUiInlineViewFactory {
    @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
    public final SysUiInlineHostView makeHostView(Context context, ViewGroup viewGroup, boolean z) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.sysui_inline_host_view, viewGroup, z);
        if (viewInflate instanceof SysUiInlineHostView) {
            return (SysUiInlineHostView) viewInflate;
        }
        return null;
    }

    @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
    public final View makePreviewView(Context context, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(R.layout.sysui_inline_loading_view, viewGroup, false);
    }

    @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
    public final SysUiInlineSurfaceView makeSurfaceView(Context context, ViewGroup viewGroup) {
        SysUiInlineSurfaceView sysUiInlineSurfaceViewMakeSurfaceView = SysUiInlineViewFactory.Default.INSTANCE.makeSurfaceView(context, viewGroup);
        if (sysUiInlineSurfaceViewMakeSurfaceView != null) {
            sysUiInlineSurfaceViewMakeSurfaceView.setId(R.id.sysui_inline_surfaceview);
        }
        return sysUiInlineSurfaceViewMakeSurfaceView;
    }
}
