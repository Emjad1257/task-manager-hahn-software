import { api } from "./axios";
import type { ProjectDto, ProjectProgressDto } from "../types/dto";

// ================== GET ALL ==================
export async function getProjects(): Promise<ProjectDto[]> {
  const res = await api.get<ProjectDto[]>("/api/projects");
  return res.data;
}

// ================== GET ONE ==================
export async function getProjectById(id: string): Promise<ProjectDto> {
  const res = await api.get<ProjectDto>(`/api/projects/${id}`);
  return res.data;
}

// ================== CREATE ==================
export async function createProject(data: {
  title: string;
  description?: string;
}): Promise<ProjectDto> {
  const res = await api.post<ProjectDto>("/api/projects", data);
  return res.data;
}

// ================== DELETE ==================
export async function deleteProject(id: string): Promise<void> {
  await api.delete(`/api/projects/${id}`);
}

// ================== PROGRESS ==================
export async function getProjectProgress(
  id: string
): Promise<ProjectProgressDto> {
  const res = await api.get<ProjectProgressDto>(
    `/api/projects/${id}/progress`
  );
  return res.data;
}
