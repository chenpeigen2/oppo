package com.oplus.systemui.notification.row.oplusgroup;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationChildrenContainer extends NotificationChildrenContainer {
    public float blurRadio;
    private final RenderNode blurRenderNode;

    public /* synthetic */ OplusNotificationChildrenContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.blurRadio <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        this.blurRenderNode.setPosition(0, 0, getWidth(), getContainingNotification().getActualHeight());
        super.dispatchDraw(this.blurRenderNode.beginRecording());
        this.blurRenderNode.endRecording();
        canvas.drawRenderNode(this.blurRenderNode);
    }

    public final float getBlurRadio() {
        return this.blurRadio;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx = this.mOverlayEx;
        if (notificationChildrenContainerOverlayEx != null) {
            notificationChildrenContainerOverlayEx.layoutGroupOverlay();
        }
        NotificationChildrenContainerExt ext = getExt();
        if (ext != null) {
            ext.layoutHeader(this);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        NotificationChildrenContainerExt ext = getExt();
        if (ext != null) {
            ext.onChildrenViewAdded(this, view);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer
    public void removeTransientView(View view) {
        super.removeTransientView(view);
        NotificationChildrenContainerExt ext = getExt();
        if (ext != null) {
            ext.onRemoveTransientView(view);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public final void setBlurRadio(float f) {
        if (this.blurRadio == f) {
            return;
        }
        this.blurRadio = f;
        RenderNode renderNode = this.blurRenderNode;
        if (f == 0.0f) {
            renderNode.setRenderEffect(null);
        } else {
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
        }
        invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    public OplusNotificationChildrenContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusNotificationChildrenContainer(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusNotificationChildrenContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.blurRenderNode = new RenderNode("OplusNotificationChildrenContainer-Blur");
    }
}
