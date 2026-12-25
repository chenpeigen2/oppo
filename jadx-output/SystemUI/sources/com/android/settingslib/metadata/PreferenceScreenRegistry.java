package com.android.settingslib.metadata;

import android.content.Context;
import android.os.Bundle;
import com.android.settingslib.datastore.KeyValueStore;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PreferenceScreenRegistry {
    private static final String TAG = "ScreenRegistry";
    public static int defaultReadPermit = 0;
    public static int defaultWritePermit = 1;
    private static PreferenceUiActionMetricsLogger preferenceUiActionMetricsLogger;
    public static final PreferenceScreenRegistry INSTANCE = new PreferenceScreenRegistry();
    private static FixedArrayMap preferenceScreenMetadataFactories = new FixedArrayMap();

    public final PreferenceScreenMetadata create(Context context, PreferenceScreenCoordinate preferenceScreenCoordinate) {
        KeyParametersSchema screenParametersSchema;
        if (!CatalystFlagProviderFactory.INSTANCE.catalystUseKeyParameters()) {
            create(context, preferenceScreenCoordinate.getScreenKey(), preferenceScreenCoordinate.getArgs());
            return null;
        }
        KeyParameters keyParameters = preferenceScreenCoordinate.getKeyParameters();
        createWithKeyParameters(context, preferenceScreenCoordinate.getScreenKey(), (keyParameters == null || (screenParametersSchema = INSTANCE.getScreenParametersSchema(preferenceScreenCoordinate.getScreenKey())) == null) ? null : screenParametersSchema.prepare(keyParameters));
        return null;
    }

    public final PreferenceScreenMetadata createScreenInstanceForMetadata(Context context, String str) {
        if (str != null && preferenceScreenMetadataFactories.get(str) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
        }
        return null;
    }

    public final PreferenceScreenMetadata createWithKeyParameters(Context context, String str, ValidatedKeyParameters validatedKeyParameters) {
        if (str == null || preferenceScreenMetadataFactories.get(str) == null) {
            return null;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final int getDefaultReadPermit() {
        return defaultReadPermit;
    }

    public final int getDefaultWritePermit() {
        return defaultWritePermit;
    }

    public final Flow getKeyParameters(Context context, String str) {
        preferenceScreenMetadataFactories.get(str);
        return FlowKt.emptyFlow();
    }

    public final KeyValueStore getKeyValueStore(Context context, PreferenceMetadata preferenceMetadata) {
        throw null;
    }

    public final Flow getParameters(Context context, String str) {
        preferenceScreenMetadataFactories.get(str);
        return FlowKt.emptyFlow();
    }

    public final FixedArrayMap getPreferenceScreenMetadataFactories() {
        return preferenceScreenMetadataFactories;
    }

    public final PreferenceUiActionMetricsLogger getPreferenceUiActionMetricsLogger() {
        return null;
    }

    public final KeyParametersSchema getScreenParametersSchema(String str) {
        preferenceScreenMetadataFactories.get(str);
        return null;
    }

    public final boolean isParameterized(Context context, String str) {
        if (preferenceScreenMetadataFactories.get(str) == null) {
            return false;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public final void setDefaultReadPermit(int i) {
        defaultReadPermit = i;
    }

    public final void setDefaultWritePermit(int i) {
        defaultWritePermit = i;
    }

    public final void setKeyValueStoreProvider(KeyValueStoreProvider keyValueStoreProvider) {
    }

    public final void setPreferenceScreenMetadataFactories(FixedArrayMap fixedArrayMap) {
        preferenceScreenMetadataFactories = fixedArrayMap;
    }

    public final void setPreferenceUiActionMetricsLogger(PreferenceUiActionMetricsLogger preferenceUiActionMetricsLogger2) {
    }

    public final PreferenceScreenMetadata createScreenInstanceForMetadata(Context context, PreferenceScreenMetadataFactory preferenceScreenMetadataFactory) {
        preferenceScreenMetadataFactory.create();
        return null;
    }

    @Deprecated
    public final PreferenceScreenMetadata create(Context context, String str, Bundle bundle) {
        if (str == null || preferenceScreenMetadataFactories.get(str) == null) {
            return null;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
