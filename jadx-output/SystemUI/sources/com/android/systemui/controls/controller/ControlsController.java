package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.os.UserHandle;
import android.service.controls.Control;
import android.service.controls.actions.ControlAction;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.util.UserAwareController;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlsController extends UserAwareController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface LoadData {
        List<ControlStatus> getAllControls();

        boolean getErrorOnLoad();

        List<String> getFavoritesIds();
    }

    void action(ComponentName componentName, ControlInfo controlInfo, ControlAction controlAction);

    void addFavorite(ComponentName componentName, CharSequence charSequence, ControlInfo controlInfo);

    boolean addSeedingFavoritesCallback(Consumer<Boolean> consumer);

    void bindComponentForPanel(ComponentName componentName);

    @Override // com.android.systemui.util.UserAwareController
    /* bridge */ /* synthetic */ default void changeUser(UserHandle userHandle) {
        super.changeUser(userHandle);
    }

    int countFavoritesForComponent(ComponentName componentName);

    @Override // com.android.systemui.util.UserAwareController
    /* synthetic */ int getCurrentUserId();

    List<StructureInfo> getFavorites();

    List<StructureInfo> getFavoritesForComponent(ComponentName componentName);

    List<ControlInfo> getFavoritesForStructure(ComponentName componentName, CharSequence charSequence);

    SelectedItem getPreferredSelection();

    void loadForComponent(ComponentName componentName, Consumer<LoadData> consumer, Consumer<Runnable> consumer2);

    void onActionResponse(ComponentName componentName, String str, int i);

    void refreshStatus(ComponentName componentName, Control control);

    boolean removeFavorites(ComponentName componentName);

    void replaceFavoritesForStructure(StructureInfo structureInfo);

    void seedFavoritesForComponents(List<ComponentName> list, Consumer<SeedResponse> consumer);

    void setPreferredSelection(SelectedItem selectedItem);

    void subscribeToFavorites(StructureInfo structureInfo);
}
