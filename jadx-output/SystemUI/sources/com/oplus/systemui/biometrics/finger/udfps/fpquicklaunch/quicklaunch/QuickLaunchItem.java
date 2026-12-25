package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.graphics.Path;
import android.graphics.Region;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchItem {
    private String appOrShortcutsName;
    private String className;
    private FrameLayout imageLayout;
    public boolean isClone;
    public boolean isItemEmpty;
    private ImageView mainImageView;
    private String packageName;
    private Path path;
    private ImageView secondImageView;
    private String shortcutId;
    private String shortcutsLabel;
    public int tag;
    public int type;
    public int userId;
    private Region validRegion;

    public final String getAppOrShortcutsName() {
        return this.appOrShortcutsName;
    }

    public final String getClassName() {
        return this.className;
    }

    public final FrameLayout getImageLayout() {
        return this.imageLayout;
    }

    public final ImageView getMainImageView() {
        return this.mainImageView;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Path getPath() {
        return this.path;
    }

    public final ImageView getSecondImageView() {
        return this.secondImageView;
    }

    public final String getShortcutId() {
        return this.shortcutId;
    }

    public final String getShortcutsLabel() {
        return this.shortcutsLabel;
    }

    public final int getTag() {
        return this.tag;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final Region getValidRegion() {
        return this.validRegion;
    }

    public final void setAppOrShortcutsName(String str) {
        this.appOrShortcutsName = str;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setClone(boolean z) {
        this.isClone = z;
    }

    public final void setImageLayout(FrameLayout frameLayout) {
        this.imageLayout = frameLayout;
    }

    public final void setItemEmpty(boolean z) {
        this.isItemEmpty = z;
    }

    public final void setMainImageView(ImageView imageView) {
        this.mainImageView = imageView;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPath(Path path) {
        this.path = path;
    }

    public final void setSecondImageView(ImageView imageView) {
        this.secondImageView = imageView;
    }

    public final void setShortcutId(String str) {
        this.shortcutId = str;
    }

    public final void setShortcutsLabel(String str) {
        this.shortcutsLabel = str;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final void setValidRegion(Region region) {
        this.validRegion = region;
    }
}
