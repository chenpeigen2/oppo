package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import android.media.RoutingChangeInfo;
import android.media.RoutingSessionInfo;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NoOpInfoMediaManager extends InfoMediaManager {
    public static final RoutingSessionInfo PLACEHOLDER_SESSION = new RoutingSessionInfo.Builder("FAKE_ROUTING_SESSION", "").addSelectedRoute("FAKE_SELECTED_ROUTE_ID").setVolumeMax(-1).setVolume(-1).build();

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void deselectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<MediaRoute2Info> getAllRoutes() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<MediaRoute2Info> getAvailableRoutesFromRouter() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getDeselectableRoutes(RoutingSessionInfo routingSessionInfo) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public Set<String> getMissingPermissions() {
        return Collections.EMPTY_SET;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public MissingPermissionsInfo getMissingPermissionsInfo() {
        return null;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<RoutingSessionInfo> getRemoteSessions() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public RouteListingPreference getRouteListingPreference() {
        return null;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public List<RoutingSessionInfo> getRoutingSessionsForPackage() {
        return List.of(PLACEHOLDER_SESSION);
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getSelectableRoutes(RoutingSessionInfo routingSessionInfo) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getSelectedRoutes(RoutingSessionInfo routingSessionInfo) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getTransferableRoutes(RoutingSessionInfo routingSessionInfo) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void registerRouter(InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void releaseSession(RoutingSessionInfo routingSessionInfo) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void requestDeviceSuggestion() {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void selectRoute(MediaRoute2Info mediaRoute2Info, RoutingSessionInfo routingSessionInfo, RoutingChangeInfo routingChangeInfo) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void setRouteVolume(MediaRoute2Info mediaRoute2Info, int i) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void setSessionVolume(RoutingSessionInfo routingSessionInfo, int i) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void startScanOnRouter() {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void stopScanOnRouter() {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void transferToRoute(MediaRoute2Info mediaRoute2Info, RoutingChangeInfo routingChangeInfo) {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final void unregisterRouter() {
    }

    @Override // com.android.settingslib.media.InfoMediaManager
    public final List getTransferableRoutes() {
        return Collections.EMPTY_LIST;
    }
}
