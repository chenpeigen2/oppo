package com.oplus.systemui.volume.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanelRowItemState {
    private PanelEntranceType entranceType;
    private Integer expandShowIndex;
    public boolean expandStarted;
    private PanelHandoffPose handoffPose;
    private Integer removeStaggerPosition;
    private Float removeStartTranslationY;
    private Float startTranslationX;

    public PanelRowItemState(PanelEntranceType panelEntranceType, Integer num, Float f, boolean z, Integer num2, Float f2, PanelHandoffPose panelHandoffPose) {
        this.entranceType = panelEntranceType;
        this.expandShowIndex = num;
        this.startTranslationX = f;
        this.expandStarted = z;
        this.removeStaggerPosition = num2;
        this.removeStartTranslationY = f2;
        this.handoffPose = panelHandoffPose;
    }

    public final PanelEntranceType getEntranceType() {
        return this.entranceType;
    }

    public final Integer getExpandShowIndex() {
        return this.expandShowIndex;
    }

    public final boolean getExpandStarted() {
        return this.expandStarted;
    }

    public final PanelHandoffPose getHandoffPose() {
        return this.handoffPose;
    }

    public final Integer getRemoveStaggerPosition() {
        return this.removeStaggerPosition;
    }

    public final Float getRemoveStartTranslationY() {
        return this.removeStartTranslationY;
    }

    public final Float getStartTranslationX() {
        return this.startTranslationX;
    }

    public final void setEntranceType(PanelEntranceType panelEntranceType) {
        this.entranceType = panelEntranceType;
    }

    public final void setExpandShowIndex(Integer num) {
        this.expandShowIndex = num;
    }

    public final void setExpandStarted(boolean z) {
        this.expandStarted = z;
    }

    public final void setHandoffPose(PanelHandoffPose panelHandoffPose) {
        this.handoffPose = panelHandoffPose;
    }

    public final void setRemoveStaggerPosition(Integer num) {
        this.removeStaggerPosition = num;
    }

    public final void setRemoveStartTranslationY(Float f) {
        this.removeStartTranslationY = f;
    }

    public final void setStartTranslationX(Float f) {
        this.startTranslationX = f;
    }
}
