import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { theme } from '../constants/theme';

interface Props {
  label: string;
  value: string;
  caption?: string;
  accent?: string;
}

export function MetricCard({ label, value, caption, accent = theme.colors.teal }: Props) {
  return (
    <View style={styles.card}>
      <View style={[styles.accent, { backgroundColor: accent }]} />
      <Text style={styles.label}>{label}</Text>
      <Text style={styles.value}>{value}</Text>
      {caption ? <Text style={styles.caption}>{caption}</Text> : null}
    </View>
  );
}

const styles = StyleSheet.create({
  card: {
    flex: 1, minWidth: 145, backgroundColor: theme.colors.surface,
    borderRadius: theme.radius.medium, padding: 16, borderWidth: 1,
    borderColor: theme.colors.border, gap: 7,
  },
  accent: { width: 28, height: 4, borderRadius: 4, marginBottom: 4 },
  label: { color: theme.colors.muted, fontSize: 12, fontWeight: '600' },
  value: { color: theme.colors.text, fontSize: 21, fontWeight: '800' },
  caption: { color: theme.colors.muted, fontSize: 11 },
});
