package com.oplus.sysuiinlineview.host.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import com.oplus.sysuiinlineview.host.view.SysUiInlineSurfaceView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SysUiInlineViewFactory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Default implements SysUiInlineViewFactory {
        public static final Default INSTANCE = new Default();

        @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
        public SysUiInlineHostView makeHostView(Context context, ViewGroup viewGroup, boolean z) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.sysui_inline_host_default_root_view, viewGroup, z);
            if (viewInflate instanceof SysUiInlineHostView) {
                return (SysUiInlineHostView) viewInflate;
            }
            return null;
        }

        @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
        public View makePreviewView(Context context, ViewGroup viewGroup) {
            return LayoutInflater.from(context).inflate(R.layout.sysui_inline_host_default_preview_view, viewGroup, false);
        }

        @Override // com.oplus.sysuiinlineview.host.widget.SysUiInlineViewFactory
        public SysUiInlineSurfaceView makeSurfaceView(Context context, ViewGroup viewGroup) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.sysui_inline_host_default_surface_view, viewGroup, false);
            if (viewInflate instanceof SysUiInlineSurfaceView) {
                return (SysUiInlineSurfaceView) viewInflate;
            }
            return null;
        }
    }

    SysUiInlineHostView makeHostView(Context context, ViewGroup viewGroup, boolean z);

    View makePreviewView(Context context, ViewGroup viewGroup);

    SysUiInlineSurfaceView makeSurfaceView(Context context, ViewGroup viewGroup);
}
