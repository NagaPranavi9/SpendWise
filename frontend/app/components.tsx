import React from "react";
import { View, Text, Pressable, ViewStyle, TextStyle } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { colors } from "./theme";

export function Page({ children }: { children: React.ReactNode }) {
  return <View style={{ flex: 1, backgroundColor: colors.bg }}>{children}</View>;
}
export function Content({ children, wide = false }: { children: React.ReactNode; wide?: boolean }) {
  return <View style={{ width: "100%", maxWidth: wide ? 1280 : 1120, alignSelf: "center", paddingHorizontal: 24, paddingTop: 27, paddingBottom: 36 }}>{children}</View>;
}
export function Heading({ title, subtitle, right }: { title: string; subtitle?: string; right?: React.ReactNode }) {
  return <View style={{ flexDirection: "row", alignItems: "center", justifyContent: "space-between", marginBottom: 24, gap: 12, flexWrap: "wrap" }}>
    <View style={{ flex: 1, minWidth: 180 }}>
      <Text style={{ color: colors.text, fontSize: 27, fontWeight: "800", letterSpacing: -0.7 }}>{title}</Text>
      {!!subtitle && <Text style={{ color: colors.muted, fontSize: 13, marginTop: 5 }}>{subtitle}</Text>}
    </View>{right}
  </View>;
}
export function Card({ children, style }: { children: React.ReactNode; style?: ViewStyle }) {
  return <View style={[{ backgroundColor: colors.white, borderRadius: 18, borderWidth: 1, borderColor: colors.border, padding: 20 }, style]}>{children}</View>;
}
export function Label({ children }: { children: React.ReactNode }) {
  return <Text style={{ color: colors.muted, fontSize: 12, fontWeight: "700", letterSpacing: 0.3 }}>{children}</Text>;
}
export function Amount({ children, positive = false, large = false }: { children: string; positive?: boolean; large?: boolean }) {
  return <Text style={{ color: positive ? colors.green : colors.text, fontSize: large ? 27 : 15, fontWeight: "800", letterSpacing: -0.5 }}>{children}</Text>;
}
export function SectionTitle({ title, action }: { title: string; action?: string }) {
  return <View style={{ flexDirection: "row", justifyContent: "space-between", alignItems: "center", marginBottom: 13 }}>
    <Text style={{ color: colors.text, fontSize: 16, fontWeight: "800" }}>{title}</Text>
    {!!action && <Text style={{ color: colors.teal, fontSize: 12, fontWeight: "700" }}>{action}</Text>}
  </View>;
}
export function ActionCard({ icon, title, description, onPress, tint = colors.softBlue }: { icon: keyof typeof Ionicons.glyphMap; title: string; description: string; onPress: () => void; tint?: string }) {
  return <Pressable onPress={onPress} style={({ pressed }) => ({ backgroundColor: colors.white, borderColor: colors.border, borderWidth: 1, borderRadius: 16, padding: 17, flexDirection: "row", alignItems: "center", gap: 13, opacity: pressed ? 0.75 : 1 })}>
    <View style={{ width: 42, height: 42, borderRadius: 13, backgroundColor: tint, alignItems: "center", justifyContent: "center" }}><Ionicons name={icon} size={20} color={colors.navy} /></View>
    <View style={{ flex: 1 }}><Text style={{ color: colors.text, fontSize: 14, fontWeight: "800" }}>{title}</Text><Text style={{ color: colors.muted, fontSize: 11, marginTop: 4 }}>{description}</Text></View>
    <Ionicons name="chevron-forward" size={17} color={colors.muted} />
  </Pressable>;
}
