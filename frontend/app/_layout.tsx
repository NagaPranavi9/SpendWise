import React from "react";
import { View, Text, Pressable, ScrollView, useWindowDimensions, Platform } from "react-native";
import { Stack, usePathname, useRouter } from "expo-router";
import { SafeAreaView } from "react-native-safe-area-context";
import { Ionicons } from "@expo/vector-icons";
import { colors } from "./theme";

const primary = [
  { label: "Home", route: "/", icon: "grid-outline" as const, activeIcon: "grid" as const },
  { label: "Activity", route: "/transactions", icon: "swap-horizontal-outline" as const, activeIcon: "swap-horizontal" as const },
  { label: "Insights", route: "/analytics", icon: "stats-chart-outline" as const, activeIcon: "stats-chart" as const },
  { label: "More", route: "/more", icon: "apps-outline" as const, activeIcon: "apps" as const },
];

function NavItem({ item, active, onPress, compact = false }: any) {
  return (
    <Pressable onPress={onPress} style={({ pressed }) => [
      compact ? styles.bottomItem : styles.sideItem,
      active && (compact ? styles.bottomActive : styles.sideActive),
      pressed && { opacity: 0.75 }
    ]}>
      <Ionicons name={active ? item.activeIcon : item.icon} size={compact ? 21 : 19} color={active ? colors.teal : colors.muted} />
      <Text style={[compact ? styles.bottomLabel : styles.sideLabel, active && { color: compact ? colors.teal : "#FFFFFF", fontWeight: "700" }]}>{item.label}</Text>
    </Pressable>
  );
}

export default function RootLayout() {
  const pathname = usePathname();
  const router = useRouter();
  const { width } = useWindowDimensions();
  const desktop = Platform.OS === "web" && width >= 900;
  const active = (route: string) => route === "/" ? pathname === "/" : pathname === route || pathname.startsWith(route + "/");

  return (
    <SafeAreaView style={styles.safe}>
      <View style={styles.shell}>
        {desktop && (
          <View style={styles.sidebar}>
            <View style={styles.brandRow}>
              <View style={styles.brandMark}><Ionicons name="wallet" size={20} color="#FFFFFF" /></View>
              <View>
                <Text style={styles.brand}>spendwise</Text>
                <Text style={styles.brandSub}>PERSONAL FINANCE</Text>
              </View>
            </View>
            <Text style={styles.navCaption}>WORKSPACE</Text>
            {primary.map(item => <NavItem key={item.route} item={item} active={active(item.route)} onPress={() => router.push(item.route as any)} />)}
            <View style={{ flex: 1 }} />
            <View style={styles.sidebarNote}>
              <Ionicons name="shield-checkmark-outline" size={18} color={colors.teal} />
              <Text style={styles.sidebarNoteTitle}>Your money, clearly.</Text>
              <Text style={styles.sidebarNoteText}>A single view of your spending and financial habits.</Text>
            </View>
            <Pressable style={styles.profileRow} onPress={() => router.push("/settings" as any)}>
              <View style={styles.avatar}><Text style={styles.avatarText}>S</Text></View>
              <View style={{ flex: 1 }}>
                <Text style={styles.profileName}>Demo profile</Text>
                <Text style={styles.profileSub}>Personal account</Text>
              </View>
              <Ionicons name="settings-outline" size={18} color="#AAB6C8" />
            </Pressable>
          </View>
        )}
        <View style={styles.main}>
          {!desktop && (
            <View style={styles.mobileHeader}>
              <View style={styles.brandMarkSmall}><Ionicons name="wallet" size={17} color="#FFFFFF" /></View>
              <Text style={styles.mobileBrand}>spendwise</Text>
              <View style={{ flex: 1 }} />
              <View style={styles.demoPill}><View style={styles.demoDot} /><Text style={styles.demoText}>DEMO DATA</Text></View>
            </View>
          )}
          <View style={styles.routeArea}>
            <Stack screenOptions={{ headerShown: false, contentStyle: { backgroundColor: colors.bg } }}>
              <Stack.Screen name="index" />
              <Stack.Screen name="transactions" />
              <Stack.Screen name="analytics" />
              <Stack.Screen name="more" />
              <Stack.Screen name="accounts" />
              <Stack.Screen name="budgets" />
              <Stack.Screen name="recurring" />
              <Stack.Screen name="import" />
              <Stack.Screen name="settings" />
              <Stack.Screen name="login" />
            </Stack>
          </View>
          {!desktop && pathname !== "/login" && (
            <View style={styles.bottomBar}>
              {primary.map(item => <NavItem key={item.route} compact item={item} active={active(item.route)} onPress={() => router.push(item.route as any)} />)}
            </View>
          )}
        </View>
      </View>
    </SafeAreaView>
  );
}

const styles: any = {
  safe: { flex: 1, backgroundColor: colors.bg },
  shell: { flex: 1, flexDirection: "row", backgroundColor: colors.bg },
  sidebar: { width: 252, backgroundColor: colors.navy, paddingHorizontal: 20, paddingTop: 28, paddingBottom: 18 },
  brandRow: { flexDirection: "row", alignItems: "center", gap: 11, marginBottom: 48 },
  brandMark: { width: 40, height: 40, borderRadius: 13, backgroundColor: colors.teal, alignItems: "center", justifyContent: "center" },
  brand: { color: "#FFFFFF", fontSize: 20, fontWeight: "800", letterSpacing: -0.6 },
  brandSub: { color: "#8796AD", fontSize: 9, letterSpacing: 1.4, marginTop: 3, fontWeight: "700" },
  navCaption: { color: "#71819A", fontSize: 10, letterSpacing: 1.5, fontWeight: "800", marginBottom: 12, marginLeft: 12 },
  sideItem: { minHeight: 48, borderRadius: 12, flexDirection: "row", alignItems: "center", gap: 13, paddingHorizontal: 13, marginBottom: 6 },
  sideActive: { backgroundColor: "#243550" },
  sideLabel: { color: "#B6C1D1", fontSize: 14, fontWeight: "600" },
  sidebarNote: { backgroundColor: "#1B2C46", borderRadius: 14, padding: 15, marginBottom: 18, gap: 7 },
  sidebarNoteTitle: { color: "#FFFFFF", fontSize: 13, fontWeight: "700" },
  sidebarNoteText: { color: "#9AA9BE", fontSize: 11, lineHeight: 17 },
  profileRow: { borderTopWidth: 1, borderTopColor: "#2B3B53", paddingTop: 16, flexDirection: "row", alignItems: "center", gap: 10 },
  avatar: { width: 34, height: 34, borderRadius: 17, backgroundColor: "#36516D", alignItems: "center", justifyContent: "center" },
  avatarText: { color: "#FFFFFF", fontWeight: "800" },
  profileName: { color: "#FFFFFF", fontSize: 12, fontWeight: "700" },
  profileSub: { color: "#8292A9", fontSize: 10, marginTop: 2 },
  main: { flex: 1, minWidth: 0 },
  routeArea: { flex: 1 },
  mobileHeader: { height: 58, backgroundColor: "#FFFFFF", borderBottomWidth: 1, borderBottomColor: colors.border, flexDirection: "row", alignItems: "center", paddingHorizontal: 17, gap: 9 },
  brandMarkSmall: { width: 29, height: 29, borderRadius: 9, backgroundColor: colors.teal, alignItems: "center", justifyContent: "center" },
  mobileBrand: { color: colors.navy, fontSize: 18, fontWeight: "800", letterSpacing: -0.5 },
  demoPill: { flexDirection: "row", alignItems: "center", gap: 6, backgroundColor: "#E8F8F5", borderRadius: 20, paddingHorizontal: 10, paddingVertical: 6 },
  demoDot: { width: 6, height: 6, borderRadius: 3, backgroundColor: colors.teal },
  demoText: { color: "#087F70", fontSize: 9, fontWeight: "800", letterSpacing: 0.7 },
  bottomBar: { height: 64, backgroundColor: "#FFFFFF", borderTopWidth: 1, borderTopColor: colors.border, flexDirection: "row", alignItems: "center", justifyContent: "space-around", paddingHorizontal: 5 },
  bottomItem: { flex: 1, alignItems: "center", justifyContent: "center", gap: 3, height: 56, borderRadius: 10 },
  bottomActive: { backgroundColor: "#EFFAF8" },
  bottomLabel: { color: colors.muted, fontSize: 10, fontWeight: "600" }
};
