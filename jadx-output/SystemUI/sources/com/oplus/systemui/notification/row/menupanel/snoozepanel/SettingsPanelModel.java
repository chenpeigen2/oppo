package com.oplus.systemui.notification.row.menupanel.snoozepanel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SettingsPanelModel {
    public int bottomLocatorMarginTop;
    public int btnCommonMarginTop;
    public int btnPanelMarginTop;
    private String closeButtonClickAction;
    private final Context context;
    private Function1 doClickAction;
    public boolean isLargeSpaceMargin;
    private NormalSettingsContent panelContent;
    private Drawable pkgIcon;
    private String pkgName;
    private String appName = "";
    private String channelName = "";
    private String hintString = "";
    public int contentType = -1;
    public int appUid = -1;
    private int[] originMarginTop = new int[2];
    private final ButtonTemplate buttonCommon = new ButtonTemplate();
    private final List<ButtonModel> actions = new ArrayList();

    public SettingsPanelModel(Context context) {
        this.context = context;
    }

    public final void clearActions() {
        this.actions.clear();
    }

    public final List<ButtonModel> getActions() {
        return this.actions;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getAppUid() {
        return this.appUid;
    }

    public final int getBottomLocatorMarginTop() {
        return this.bottomLocatorMarginTop;
    }

    public final int getBtnCommonMarginTop() {
        return this.btnCommonMarginTop;
    }

    public final int getBtnPanelMarginTop() {
        return this.btnPanelMarginTop;
    }

    public final ButtonTemplate getButtonCommon() {
        return this.buttonCommon;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getCloseButtonClickAction() {
        return this.closeButtonClickAction;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final Function1 getDoClickAction() {
        return this.doClickAction;
    }

    public final String getHintString() {
        return this.hintString;
    }

    public final int[] getOriginMarginTop() {
        return this.originMarginTop;
    }

    public final NormalSettingsContent getPanelContent() {
        return this.panelContent;
    }

    public final Drawable getPkgIcon() {
        return this.pkgIcon;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final void resetActionsCheckedState() {
        Iterator<T> it = this.actions.iterator();
        while (it.hasNext()) {
            ((ButtonModel) it.next()).getTemplate().setChecked(false);
        }
    }

    public final void resetModel() {
        this.pkgIcon = null;
        this.appName = "";
        this.channelName = "";
        this.hintString = "";
        this.contentType = -1;
        this.closeButtonClickAction = null;
        this.appUid = -1;
        this.pkgName = null;
        this.isLargeSpaceMargin = false;
        Arrays.fill(this.originMarginTop, 0);
        this.panelContent = null;
        this.btnPanelMarginTop = 0;
        this.btnCommonMarginTop = 0;
        this.bottomLocatorMarginTop = 0;
        clearActions();
        this.doClickAction = null;
    }

    public final void resolveModel() {
        this.closeButtonClickAction = "close_panel";
    }

    public final void setAppModifiable(boolean z) {
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppUid(int i) {
        this.appUid = i;
    }

    public final void setBottomLocatorMarginTop(int i) {
        this.bottomLocatorMarginTop = i;
    }

    public final void setBtnCommonMarginTop(int i) {
        this.btnCommonMarginTop = i;
    }

    public final void setBtnPanelMarginTop(int i) {
        this.btnPanelMarginTop = i;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setChannelVisible(boolean z) {
    }

    public final void setCloseButtonClickAction(String str) {
        this.closeButtonClickAction = str;
    }

    public final void setContentType(int i) {
        this.contentType = i;
    }

    public final void setDoClickAction(Function1 function1) {
        this.doClickAction = function1;
    }

    public final void setHintString(String str) {
        this.hintString = str;
    }

    public final void setLargeSpaceMargin(boolean z) {
        this.isLargeSpaceMargin = z;
    }

    public final void setOriginMarginTop(int[] iArr) {
        this.originMarginTop = iArr;
    }

    public final void setPanelContent(NormalSettingsContent normalSettingsContent) {
        this.panelContent = normalSettingsContent;
    }

    public final void setPkgIcon(Drawable drawable) {
        this.pkgIcon = drawable;
    }

    public final void setPkgName(String str) {
        this.pkgName = str;
    }
}
