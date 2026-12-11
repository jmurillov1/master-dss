import { defineConfig } from 'astro/config';
import starlight from '@astrojs/starlight';
import mermaid from 'astro-mermaid';
import { unified } from '@astrojs/markdown-remark';
import remarkMath from 'remark-math';
import rehypeKatex from 'rehype-katex';

export default defineConfig({
  site: 'https://jmurillov1.github.io',
  base: '/master-dss',
  markdown: {
    processor: unified({
      remarkPlugins: [remarkMath],
      rehypePlugins: [rehypeKatex],
    }),
  },
  integrations: [
    mermaid({ theme: 'default', autoTheme: true }),
    starlight({
      title: {
        es: 'Desarrollo de Software Seguro',
        en: 'Secure Software Development',
      },
      defaultLocale: 'root',
      locales: {
        root: { label: 'Español', lang: 'es' },
        en: { label: 'English', lang: 'en' },
      },
      social: [
        { icon: 'github', label: 'GitHub', href: 'https://github.com/jmurillov1/master-dss' },
      ],
      head: [
        { tag: 'link', attrs: { rel: 'icon', href: '/master-dss/favicon.ico', sizes: '32x32' } },
        {
          tag: 'link',
          attrs: {
            rel: 'stylesheet',
            href: 'https://cdn.jsdelivr.net/npm/katex@0.16.11/dist/katex.min.css',
          },
        },
      ],
      customCss: ['./src/styles/custom.css'],
      sidebar: [
        {
          label: 'Fundamentos',
          translations: { en: 'Fundamentals' },
          items: [{ autogenerate: { directory: 'fundamentals' } }],
        },
        {
          label: 'OWASP Top 10:2025',
          items: [{ autogenerate: { directory: 'owasp-top-10-2025' } }],
        },
        {
          label: 'Ciclo de vida seguro',
          translations: { en: 'Secure lifecycle' },
          items: [{ autogenerate: { directory: 'secure-lifecycle' } }],
        },
        {
          label: 'Metodologías',
          translations: { en: 'Methodologies' },
          items: [{ autogenerate: { directory: 'methodologies' } }],
        },
        {
          label: 'OWASP ASVS 5.0.0',
          items: [{ autogenerate: { directory: 'asvs-5' } }],
        },
        {
          label: 'Glosario',
          translations: { en: 'Glossary' },
          slug: 'glossary',
        },
        { label: 'Referencias', translations: { en: 'References' }, slug: 'references' },
      ],
    }),
  ],
});
